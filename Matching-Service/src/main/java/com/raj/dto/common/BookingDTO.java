package com.raj.dto.common;

import lombok.Data;

@Data
public class BookingDTO {
	
	private Long bookingId;

    private Long customerId;

    private Long electricianId;

    private String description;

    private Double customerLat;

    private Double customerLng;

    private Double amount;

    private String status;

}
