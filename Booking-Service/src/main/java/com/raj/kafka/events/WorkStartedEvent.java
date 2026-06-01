package com.raj.kafka.events;

import lombok.Data;

@Data
public class WorkStartedEvent {
	
    private Long bookingId;

    private Long electricianId;

}
