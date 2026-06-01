package com.raj.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.raj.enums.BookingStatus;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "BOOKINGS")
@Data
public class BookingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    private Long customerId;

    private Long electricianId;

    private String description;

    // CUSTOMER SNAPSHOT LOCATION
    private Double customerLat;

    private Double customerLng;

    private Double totalAmount;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

		
		@CreationTimestamp
		@Column(insertable = true, updatable = false)
		private LocalDateTime createdOn;
		
		@UpdateTimestamp
		@Column(insertable = false, updatable = true)
		private LocalDateTime updatedOn;
		
	
	
	

}
