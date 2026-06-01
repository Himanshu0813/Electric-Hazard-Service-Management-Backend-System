package com.raj.payment.events;

import lombok.Data;

@Data
public class PaymentFailedEvent {
	
	    private Long bookingId;

	    private String reason;

}
