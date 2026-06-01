package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.raj.dto.request.RefundRequestDTO;
import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.payment.events.PaymentRequestEvent;
import com.raj.service.IPaymentService;
import com.raj.service.IRefundService;

import lombok.RequiredArgsConstructor;

@Service
public class PaymentConsumer {
	
	@Autowired
	private IPaymentService paymentService;
	
	@KafkaListener(topics = KafkaTopics.PAYMENT_REQUESTED, groupId = "payment-group")
	public void consume(PaymentRequestEvent event) {
		paymentService.processPayment(event);
	}

}
