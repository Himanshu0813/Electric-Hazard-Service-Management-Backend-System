package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.raj.kafka.events.LocationUpdateEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;

@Component
public class LocationUpdateProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendLocation(
            LocationUpdateEvent event) {

        kafkaTemplate.send(
                KafkaTopics.LOCATION_UPDATE,
                event);
    }
}