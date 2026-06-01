package com.raj.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.internal.BookingDTO;
import com.raj.dto.response.PaymentResponseDTO;
import com.raj.entity.PaymentEntity;
import com.raj.integration.feign.BookingClient;
import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.kafka.producer.PaymentProducer;
import com.raj.payment.enums.PaymentStatus;
import com.raj.payment.events.PaymentFailedEvent;
import com.raj.payment.events.PaymentRequestEvent;
import com.raj.payment.events.PaymentSuccessEvent;
import com.raj.repository.PaymentRepository;

@Service
public class PaymentMgmtServiceImpl implements IPaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private BookingClient bookingClient;

    @Autowired
    private PaymentProducer paymentProducer;

    @Override
    public PaymentResponseDTO createPayment(Long bookingId) {

        paymentRepo.findByBookingId(bookingId)
                .ifPresent(p -> {
                    throw new RuntimeException("Payment already exists");
                });

        BookingDTO booking = bookingClient.getBookingById(bookingId);

        // ================================
        // LOCATION VALIDATION (IMPORTANT FIX)
        // ================================
        if (booking.getCustomerLat() == null ||
            booking.getCustomerLng() == null) {

            throw new RuntimeException("Booking location missing");
        }

        PaymentEntity payment = new PaymentEntity();

        payment.setBookingId(bookingId);
        payment.setCustomerId(booking.getCustomerId());
        payment.setAmount(booking.getTotalAmount());
        payment.setTransactionId("TXN-" + UUID.randomUUID());
        payment.setStatus(PaymentStatus.CREATED);
        payment.setCurrency("INR");
        payment.setRetryCount(0);

        paymentRepo.save(payment);

        PaymentResponseDTO response = new PaymentResponseDTO();
        response.setPaymentId(payment.getPaymentId());
        response.setBookingId(payment.getBookingId());
        response.setAmount(payment.getAmount());
        response.setTransactionId(payment.getTransactionId());
        response.setStatus(payment.getStatus());

        return response;
    }

    // ================================
    // NEW METHOD: TRIGGER PAYMENT
    // ================================
    public void triggerPayment(Long bookingId) {

        PaymentRequestEvent event = new PaymentRequestEvent();
        event.setBookingId(bookingId);

        paymentProducer.send(
                KafkaTopics.PAYMENT_REQUESTED,
                event
        );
    }

    @Override
    public PaymentResponseDTO getPayment(Long bookingId) {

        PaymentEntity payment = paymentRepo.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        PaymentResponseDTO response = new PaymentResponseDTO();

        response.setPaymentId(payment.getPaymentId());
        response.setBookingId(payment.getBookingId());
        response.setAmount(payment.getAmount());
        response.setTransactionId(payment.getTransactionId());
        response.setRazorpayOrderId(payment.getRazorpayOrderId());
        response.setStatus(payment.getStatus());

        return response;
    }

    @Override
    public void processPayment(PaymentRequestEvent event) {

        PaymentEntity payment = paymentRepo.findByBookingId(event.getBookingId())
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        try {

            boolean success = Math.random() > 0.3;

            if (success) {

                payment.setStatus(PaymentStatus.SUCCESS);
                payment.setPaymentTime(LocalDateTime.now());
                payment.setRazorpayPaymentId("PAY_" + UUID.randomUUID());

                paymentRepo.save(payment);

                PaymentSuccessEvent successEvent = new PaymentSuccessEvent();
                successEvent.setBookingId(payment.getBookingId());
                successEvent.setTransactionId(payment.getTransactionId());
                successEvent.setRazorpayPaymentId(payment.getRazorpayPaymentId());

                paymentProducer.send(KafkaTopics.PAYMENT_SUCCESS, successEvent);

            } else {

                payment.setStatus(PaymentStatus.FAILED);
                paymentRepo.save(payment);

                PaymentFailedEvent failedEvent = new PaymentFailedEvent();
                failedEvent.setBookingId(payment.getBookingId());
                failedEvent.setReason("PAYMENT FAILED");

                paymentProducer.send(KafkaTopics.PAYMENT_FAILED, failedEvent);
            }

        } catch (Exception ex) {

            payment.setStatus(PaymentStatus.FAILED);
            paymentRepo.save(payment);
        }
    }
}