package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.WorkCompletedEvent;
import com.raj.kafka.events.WorkStartedEvent;

@Service
public class WorkStatusProducer {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void sendWorkStarted(
            WorkStartedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.WORK_STARTED,
                event.getBookingId().toString(),
                event);
    }

    public void sendWorkCompleted(
            WorkCompletedEvent event) {

        kafkaTemplate.send(
                KafkaTopics.WORK_COMPLETED,
                event.getBookingId().toString(),
                event);
    }
}