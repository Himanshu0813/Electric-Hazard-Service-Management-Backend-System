package com.raj.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.raj.payment.enums.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Table(name="PAYMENT")
public class PaymentEntity {
	
	    @Id
	    @SequenceGenerator(name = "payment_seq_gen", sequenceName = "PAYMENT_SEQ", initialValue = 1, allocationSize = 1 )
	    @GeneratedValue( generator = "payment_seq_gen",  strategy = GenerationType.SEQUENCE)
	    private Long paymentId;

	    private Long bookingId;
	    
	    private Long customerId;

	    private Double amount;

	    private String razorpayOrderId;

	    private String razorpayPaymentId;

	    @NonNull
	    private String transactionId;

	    @Enumerated(EnumType.STRING)
	    private PaymentStatus status;
	    
	    private String currency;

	    private String paymentMethod;

	    private LocalDateTime paymentTime;
	    
	    private Integer retryCount;

	    @CreationTimestamp
		@Column(insertable = true, updatable = false)
		private LocalDateTime createdOn;
		
		@UpdateTimestamp
		@Column(insertable = false, updatable = true)
		private LocalDateTime updatedOn;
	
		
	
	    
	

}
