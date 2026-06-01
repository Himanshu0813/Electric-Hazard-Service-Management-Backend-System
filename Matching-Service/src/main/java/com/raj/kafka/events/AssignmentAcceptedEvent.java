package com.raj.kafka.events;

import lombok.Data;

@Data
public class AssignmentAcceptedEvent {

    private Long bookingId;

    private Long electricianId;
}