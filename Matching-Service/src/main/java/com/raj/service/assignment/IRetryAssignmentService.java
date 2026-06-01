package com.raj.service.assignment;

import com.raj.dto.request.RetryRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;

public interface IRetryAssignmentService {
	
	public AssignmentResponseDTO retryAssignment(RetryRequestDTO request);
}
