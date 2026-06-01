package com.raj.kafka.events;

import lombok.Data;

@Data
public class MatchFoundEvent {

    private Long bookingId;

    private Long electricianId;
    
}
