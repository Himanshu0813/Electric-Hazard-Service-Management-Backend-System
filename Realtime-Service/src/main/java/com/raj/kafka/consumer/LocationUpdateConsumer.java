package com.raj.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.kafka.events.LocationUpdateEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;

@Component
public class LocationUpdateConsumer {

    @KafkaListener(
            topics = KafkaTopics.LOCATION_UPDATE,
            groupId = "realtime-group")
    public void consume(
            LocationUpdateEvent event) {

        System.out.println(
                "Live Location Received : "
                        + event.getUserId());
    }
}