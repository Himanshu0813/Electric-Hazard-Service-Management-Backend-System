package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.AssignmentAcceptedEvent;
import com.raj.kafka.events.AssignmentRejectedEvent;

@Service
public class AssignmentEventProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    // =========================
    // ASSIGNMENT ACCEPTED
    // =========================
    public void sendAssignmentAccepted(
            AssignmentAcceptedEvent event) {

        System.out.println(
                "ASSIGNMENT_ACCEPTED : " + event);

        kafkaTemplate.send(
                KafkaTopics.ASSIGNMENT_ACCEPTED,
                event.getBookingId().toString(),
                event);
    }

    // =========================
    // ASSIGNMENT REJECTED
    // =========================
    public void sendAssignmentRejected(
            AssignmentRejectedEvent event) {
    	
    	 System.out.println(
    	            "ASSIGNMENT_REJECTED SENT : "
    	                    + event.getBookingId());

        System.out.println(
                "ASSIGNMENT_REJECTED : " + event);

        kafkaTemplate.send(
                KafkaTopics.ASSIGNMENT_REJECTED,
                event.getBookingId().toString(),
                event);
    }
}