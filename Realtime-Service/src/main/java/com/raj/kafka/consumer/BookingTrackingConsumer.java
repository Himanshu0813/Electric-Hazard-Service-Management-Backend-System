package com.raj.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.kafka.events.TrackingStartedEvent;
import com.raj.kafka.events.TrackingStoppedEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;

@Component
public class BookingTrackingConsumer {

    @KafkaListener(
            topics = KafkaTopics.TRACKING_STARTED,
            groupId = "realtime-group")
    public void consumeTrackingStarted(
            TrackingStartedEvent event) {

        System.out.println(
                "Tracking Started : "
                + event.getBookingId());
    }

    @KafkaListener(
            topics = KafkaTopics.TRACKING_STOPPED,
            groupId = "realtime-group")
    public void consumeTrackingStopped(
            TrackingStoppedEvent event) {

        System.out.println(
                "Tracking Stopped : "
                + event.getBookingId());
    }
}