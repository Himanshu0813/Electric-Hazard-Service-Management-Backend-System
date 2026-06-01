package com.raj.dto.pricing;

import com.raj.enums.PricingType;

import lombok.Data;

@Data
public class ServiceItemDTO {

    private String serviceName;

    private PricingType pricingType;

    // FIXED
    private Double fixedPrice;

    // HOURLY
    private Double hours;

    private Double ratePerHour;

    // PART
    private Integer quantity;

    private Double pricePerUnit;
}