package com.raj.kafka.events;

import lombok.Data;

@Data
public class TrackingStartedEvent {

    private Long bookingId;

    private Long customerId;

    private Long electricianId;
}