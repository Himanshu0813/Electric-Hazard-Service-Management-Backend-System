package com.raj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.raj.entity.RejectedAssignment;

public interface RejectedAssignmentRepository  extends JpaRepository<RejectedAssignment, Long> {

	List<RejectedAssignment> findByBookingId(Long bookingId);
	
}
