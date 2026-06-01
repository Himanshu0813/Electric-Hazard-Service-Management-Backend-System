package com.raj.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.constants.RazorpayConstants;
import com.raj.dto.request.RazorpayOrderRequestDTO;
import com.raj.dto.response.RazorpayOrderResponseDTO;
import com.raj.entity.PaymentEntity;
import com.raj.payment.enums.PaymentStatus;
import com.raj.repository.PaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class RazorpayMgmtServiceImpl
        implements IRazorpayService {

    @Autowired
    private RazorpayClient razorpayClient;

    @Autowired
    private PaymentRepository paymentRepo;

    @Override
    public RazorpayOrderResponseDTO createOrder(
            RazorpayOrderRequestDTO request)
            throws Exception {

        PaymentEntity payment =
                paymentRepo.findByBookingId(
                        request.getBookingId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Payment not found"));

        JSONObject orderRequest =
                new JSONObject();

        orderRequest.put(
                RazorpayConstants.AMOUNT,
                payment.getAmount() * 100);

        orderRequest.put(
                RazorpayConstants.CURRENCY,
                RazorpayConstants.INR);

        orderRequest.put(
                RazorpayConstants.RECEIPT,
                payment.getTransactionId());

        Order order =
                razorpayClient.orders
                        .create(orderRequest);

        payment.setRazorpayOrderId(
                order.get("id"));

        payment.setStatus(
                PaymentStatus.PENDING);

        paymentRepo.save(payment);

        RazorpayOrderResponseDTO response =
                new RazorpayOrderResponseDTO();

        response.setOrderId(
                order.get("id"));

        response.setAmount(
                payment.getAmount());

        response.setCurrency(
                order.get("currency"));

        response.setStatus(
                order.get("status"));

        return response;
    }
}