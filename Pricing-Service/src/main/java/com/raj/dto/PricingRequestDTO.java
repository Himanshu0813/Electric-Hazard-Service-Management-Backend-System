package com.raj.dto;

import java.util.List;

import lombok.Data;

@Data
public class PricingRequestDTO {

    private Long bookingId;

    private List<ServiceItemDTO> items;
}