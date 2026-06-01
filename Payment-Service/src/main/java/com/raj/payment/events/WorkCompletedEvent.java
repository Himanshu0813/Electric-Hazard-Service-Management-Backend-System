package com.raj.payment.events;

import lombok.Data;

@Data
public class WorkCompletedEvent {

    private Long bookingId;

    private Long electricianId;
}