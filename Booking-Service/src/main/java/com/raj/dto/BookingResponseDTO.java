package com.raj.dto;

import java.time.LocalDateTime;

import com.raj.enums.BookingStatus;

import lombok.Data;

@Data
public class BookingResponseDTO {

    private Long bookingId;

    private Long customerId;

    private Long electricianId;

    private String description;

    private Double customerLat;

    private Double customerLng;

    private Double totalAmount;

    private BookingStatus status;

    private LocalDateTime createdOn;

    private LocalDateTime updatedOn;
}