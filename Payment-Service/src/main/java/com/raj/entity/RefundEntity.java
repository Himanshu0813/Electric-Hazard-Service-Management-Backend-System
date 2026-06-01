package com.raj.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.raj.payment.enums.RefundStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "REFUND")
@Data
public class RefundEntity {

	@Id
	@SequenceGenerator( name = "refund_seq_gen", sequenceName = "REFUND_SEQ", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "refund_seq_gen")
	private Long refundId;
	
    private Long paymentId;

    private Double refundAmount;

    private String refundTransactionId;

    private String reason;

    @Enumerated(EnumType.STRING)
    private RefundStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;

}