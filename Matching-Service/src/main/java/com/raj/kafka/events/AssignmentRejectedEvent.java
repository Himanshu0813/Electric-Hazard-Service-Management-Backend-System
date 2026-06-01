package com.raj.kafka.events;

import lombok.Data;

@Data
public class AssignmentRejectedEvent {

    private Long bookingId;

    private Long electricianId;
}	