package com.raj.payment.events;

import lombok.Data;

@Data
public class PaymentSuccessEvent {
	
	private Long bookingId;
	
	private String transactionId;
	
	private String razorpayPaymentId;

}
