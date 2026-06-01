package com.raj.kafka.events;

import lombok.Data;

@Data
public class BookingCreatedEvent {
	
	private Long bookingId;

    private Long customerId;
    
    private Double customerLat;

    private Double customerLng;


}
