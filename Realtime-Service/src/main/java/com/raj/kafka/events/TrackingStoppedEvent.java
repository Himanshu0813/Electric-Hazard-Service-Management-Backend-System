package com.raj.kafka.events;

import lombok.Data;

@Data
public class TrackingStoppedEvent {

    private Long bookingId;

    private Long customerId;

    private Long electricianId;
}