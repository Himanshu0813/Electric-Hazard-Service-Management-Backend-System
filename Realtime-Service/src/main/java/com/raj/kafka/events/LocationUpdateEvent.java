package com.raj.kafka.events;

import com.raj.role.Role;

import lombok.Data;

@Data
public class LocationUpdateEvent {

    private Long userId;

    private Role role;

    private Double latitude;

    private Double longitude;
}