package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.RetryRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;
import com.raj.service.assignment.IRetryAssignmentService;

@RestController
@RequestMapping("/retry")
public class RetryAssignmentController {

	@Autowired
	private IRetryAssignmentService retryService;

	@PostMapping
	public AssignmentResponseDTO retry(
			@RequestBody RetryRequestDTO request) {

		return retryService.retryAssignment(request);
	}
}
