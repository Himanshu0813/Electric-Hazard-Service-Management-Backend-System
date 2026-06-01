package com.raj.dto;

import java.util.List;

import com.raj.dto.pricing.ServiceItemDTO;

import lombok.Data;

@Data
public class BookingRequestDTO {

    private Long customerId;

    private String description;

    private Double customerLat;

    private Double customerLng;
    
    private List<ServiceItemDTO> items;
}