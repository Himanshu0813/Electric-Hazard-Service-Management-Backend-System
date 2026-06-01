package com.raj.scheduler;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.raj.entity.PaymentEntity;
import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.kafka.producer.PaymentProducer;
import com.raj.payment.enums.PaymentStatus;
import com.raj.payment.events.PaymentFailedEvent;
import com.raj.payment.events.PaymentSuccessEvent;
import com.raj.repository.PaymentRepository;

@Component
public class FailedPaymentRetryScheduler {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private PaymentProducer paymentProducer;

    // every 5 minutes
    @Scheduled(fixedRate = 300000)
    public void retryFailedPayments() {

        List<PaymentEntity> failedPayments =
                paymentRepo.findByStatus(
                        PaymentStatus.FAILED);

        for (PaymentEntity payment : failedPayments) {

            try {

                // max retry protection
                if (payment.getRetryCount() != null
                        && payment.getRetryCount() >= 3) {

                    System.out.println(
                            "Max retry reached for Payment : "
                                    + payment.getPaymentId());

                    continue;
                }

                // increase retry count
                if (payment.getRetryCount() == null) {
                    payment.setRetryCount(1);
                } else {
                    payment.setRetryCount(
                            payment.getRetryCount() + 1);
                }

                // simulate retry success/failure
                boolean success =
                        Math.random() > 0.3;

                if (success) {

                    payment.setStatus(
                            PaymentStatus.SUCCESS);

                    payment.setPaymentTime(
                            LocalDateTime.now());

                    // generate fake razorpay payment id
                    if (payment.getRazorpayPaymentId() == null) {

                        payment.setRazorpayPaymentId(
                                "PAY_" + UUID.randomUUID());
                    }

                    paymentRepo.save(payment);

                    // kafka success event
                    PaymentSuccessEvent successEvent =
                            new PaymentSuccessEvent();

                    successEvent.setBookingId(
                            payment.getBookingId());

                    successEvent.setTransactionId(
                            payment.getTransactionId());

                    successEvent.setRazorpayPaymentId(
                            payment.getRazorpayPaymentId());

                    paymentProducer.send(
                            KafkaTopics.PAYMENT_SUCCESS,
                            successEvent);

                    System.out.println(
                            "Retry Success for Payment : "
                                    + payment.getPaymentId());

                } else {

                    paymentRepo.save(payment);

                    // kafka failed event
                    PaymentFailedEvent failedEvent =
                            new PaymentFailedEvent();

                    failedEvent.setBookingId(
                            payment.getBookingId());

                    failedEvent.setReason(
                            "Retry payment failed");

                    paymentProducer.send(
                            KafkaTopics.PAYMENT_FAILED,
                            failedEvent);

                    System.out.println(
                            "Retry Failed for Payment : "
                                    + payment.getPaymentId());
                }

            } catch (Exception e) {

                System.out.println(
                        "Exception while retrying Payment : "
                                + payment.getPaymentId());

                e.printStackTrace();
            }
        }
    }
}