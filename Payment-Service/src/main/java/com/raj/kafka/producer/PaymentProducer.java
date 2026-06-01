package com.raj.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;


@Service
public class PaymentProducer {

	@Autowired
	private KafkaTemplate<String, Object> kafkaTemplate;
	
	public void send(String topic, Object event) {
		kafkaTemplate.send(topic, event);
	}
}
