package com.raj.service.assignment;

import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;

public interface IAssignmentService {
	
	public AssignmentResponseDTO assignElectrician(AssignmentRequestDTO request);

	 public void acceptAssignment(Long bookingId, Long electricianId);

	 public  void rejectAssignment(Long bookingId, Long electricianId);

	  public   void startWork(Long bookingId, Long electricianId);

	  public   void completeWork(Long bookingId, Long electricianId);
	
}
