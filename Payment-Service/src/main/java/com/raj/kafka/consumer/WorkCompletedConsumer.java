package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.payment.events.WorkCompletedEvent;
import com.raj.service.IPaymentService;

@Service
public class WorkCompletedConsumer {

    @Autowired
    private IPaymentService paymentService;

    @KafkaListener(
        topics = "work-completed",
        groupId = "payment-group"
    )
    public void consume(WorkCompletedEvent event) {

        paymentService.createPayment(event.getBookingId());
    }
}