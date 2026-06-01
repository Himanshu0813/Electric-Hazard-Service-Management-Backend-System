package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.raj.kafka.events.TrackingStartedEvent;
import com.raj.kafka.events.TrackingStoppedEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;

@Service
public class TrackingProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    // =========================
    // TRACKING STARTED
    // =========================
    public void sendTrackingStarted(TrackingStartedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.TRACKING_STARTED,
                event
        );

        System.out.println("Kafka EVENT SENT -> TRACKING STARTED: " + event.getBookingId());
    }

    // =========================
    // TRACKING STOPPED
    // =========================
    public void sendTrackingStopped(TrackingStoppedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.TRACKING_STOPPED,
                event
        );

        System.out.println("Kafka EVENT SENT -> TRACKING STOPPED: " + event.getBookingId());
    }
}