package com.raj.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raj.entity.AssignmentRecord;
import com.raj.enums.AssignmentStatus;

public interface AssignmentRepository extends JpaRepository<AssignmentRecord, Long> {

	public Optional<AssignmentRecord> findByBookingId(Long bookingId);
	
	List<AssignmentRecord> findByStatus(AssignmentStatus status);
}
