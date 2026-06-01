package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.MatchFoundEvent;
import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.service.assignment.IAssignmentService;

@Service
public class MatchFoundProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    // =====================================
    // PRODUCER (SEND MATCH FOUND EVENT)
    // =====================================
    public void sendMatchFound(MatchFoundEvent event) {

        kafkaTemplate.send(
                KafkaTopics.MATCH_FOUND,
                event.getBookingId().toString(),
                event
        );
    }

}