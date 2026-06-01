package com.raj.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.payment.events.RefundEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RefundProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendRefundEvent(RefundEvent event) {

        kafkaTemplate.send(
                KafkaTopics.PAYMENT_REFUND,
                event
        );
    }
}