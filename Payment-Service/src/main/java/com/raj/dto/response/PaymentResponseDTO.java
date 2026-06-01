package com.raj.dto.response;

import com.raj.payment.enums.PaymentStatus;

import lombok.Data;

@Data
public class PaymentResponseDTO {

	private Long paymentId;

    private Long bookingId;

    private Double amount;

    private String transactionId;

    private String razorpayOrderId;

    private PaymentStatus status;
	
	
}
