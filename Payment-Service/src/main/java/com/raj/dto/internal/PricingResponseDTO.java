package com.raj.dto.internal;

import java.util.List;

import lombok.Data;

@Data
public class PricingResponseDTO {
	
	    private Long bookingId;

	    private Double totalAmount;

	    private List<String> breakdown;

}
