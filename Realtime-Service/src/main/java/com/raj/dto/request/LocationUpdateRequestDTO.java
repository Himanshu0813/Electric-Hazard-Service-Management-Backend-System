package com.raj.dto.request;

import com.raj.role.Role;

import lombok.Data;

@Data
public class LocationUpdateRequestDTO {

    private Long bookingId;

    private Long userId;

    private Role role;

    private Double latitude;

    private Double longitude;
}