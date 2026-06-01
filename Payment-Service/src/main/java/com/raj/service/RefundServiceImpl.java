package com.raj.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.request.RefundRequestDTO;
import com.raj.dto.response.RefundResponseDTO;
import com.raj.entity.PaymentEntity;
import com.raj.entity.RefundEntity;
import com.raj.kafka.producer.RefundProducer;
import com.raj.payment.enums.PaymentStatus;
import com.raj.payment.enums.RefundStatus;
import com.raj.payment.events.RefundEvent;
import com.raj.repository.PaymentRepository;
import com.raj.repository.RefundRepository;

@Service
public class RefundServiceImpl implements IRefundService {

	@Autowired
    private  RefundRepository refundRepo;

	@Autowired
    private RefundProducer refundProducer;
	
	@Autowired
	private PaymentRepository paymentRepo;
	

	@Override
	public RefundResponseDTO refundPayment(RefundRequestDTO request) {

	    PaymentEntity payment =
	            paymentRepo.findById(request.getPaymentId())
	            .orElseThrow(() -> new RuntimeException("Payment not found"));

	    // ================================
	    // IMPORTANT BUSINESS RULE (ADDED)
	    // ================================
	    if (payment.getStatus() != PaymentStatus.SUCCESS) {
	        throw new RuntimeException("Only successful payments can be refunded");
	    }

	    // already refunded protection
	    if (payment.getStatus() == PaymentStatus.REFUNDED) {
	        throw new RuntimeException("Payment already refunded");
	    }

	    RefundEntity refund = new RefundEntity();

	    refund.setPaymentId(payment.getPaymentId());
	    refund.setRefundAmount(payment.getAmount());
	    refund.setReason(request.getReason());
	    refund.setRefundTransactionId("REF-" + UUID.randomUUID());
	    refund.setStatus(RefundStatus.SUCCESS);

	    refundRepo.save(refund);

	    // update payment
	    payment.setStatus(PaymentStatus.REFUNDED);
	    paymentRepo.save(payment);

	    // kafka event
	    RefundEvent event = new RefundEvent(
	            refund.getRefundId(),
	            refund.getPaymentId(),
	            refund.getRefundAmount(),
	            refund.getRefundTransactionId(),
	            refund.getStatus(),
	            refund.getReason()
	    );

	    refundProducer.sendRefundEvent(event);

	    return new RefundResponseDTO(
	            refund.getRefundId(),
	            refund.getPaymentId(),
	            refund.getRefundAmount(),
	            refund.getRefundTransactionId(),
	            refund.getStatus(),
	            "Refund Processed Successfully"
	    );
	}
}