package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.MatchFoundEvent;
import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.service.assignment.IAssignmentService;

@Service
public class MatchFoundConsumer {

    @Autowired
    private IAssignmentService assignmentService;

    // =====================================
    // CONSUMER (HANDLE MATCH FOUND EVENT)
    // =====================================
    @KafkaListener(
            topics = KafkaTopics.MATCH_FOUND,
            groupId = "matching-group"
    )
    public void handleMatchFound(MatchFoundEvent event) {

        System.out.println("MATCH_FOUND EVENT RECEIVED: " + event);

        // Build assignment request
        AssignmentRequestDTO request = new AssignmentRequestDTO();
        request.setBookingId(event.getBookingId());
        request.setElectricianId(event.getElectricianId());

        // Trigger assignment flow
        assignmentService.assignElectrician(request);
    }
}