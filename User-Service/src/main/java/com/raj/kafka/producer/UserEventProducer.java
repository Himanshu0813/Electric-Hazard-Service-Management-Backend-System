package com.raj.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.raj.kafka.events.UserEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendUserEvent(UserEvent event) {

        kafkaTemplate.send(KafkaTopics.USER_TOPIC, event.getUserId().toString(), event);
    }
}