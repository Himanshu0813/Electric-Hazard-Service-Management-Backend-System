package com.raj.dto;

import com.raj.enums.PricingType;

import lombok.Data;

@Data
public class ServiceItemDTO {

	private String serviceName;
	private PricingType pricingType;
	
	//for fixed
	private Double fixedPrice;
	
	// for HOURLY
    private Double hours;
    private Double ratePerHour;

    // for PART
    private Integer quantity;
    private Double pricePerUnit;
	
}
