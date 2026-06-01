package com.raj.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.raj.entity.PaymentEntity;
import com.raj.payment.enums.PaymentStatus;

@Repository("paymentRepo")
public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {

	public Optional<PaymentEntity> findByBookingId(Long bookingId);

	public Optional<PaymentEntity> findByRazorpayOrderId(String orderId);
	
	public List<PaymentEntity> findByStatus(PaymentStatus status);
}
