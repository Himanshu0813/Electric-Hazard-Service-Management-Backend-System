package com.raj.dto.pricing;

import java.util.List;

import lombok.Data;

@Data
public class PricingRequestDTO {

    private Long bookingId;

    private List<ServiceItemDTO> items;
}