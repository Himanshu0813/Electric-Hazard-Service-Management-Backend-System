package com.raj.controller;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.constants.PaymentConstants;

@RestController
public class HealthController {
	
	@GetMapping("/health")
    public ResponseEntity<?> healthCheck() {
	
	     Map<String, Object> response  = new HashMap<>();
	     
	     response.put("service", "PAYEMENT-SERVICE");
	     response.put("status", "UP");
	     response.put("timestamp", LocalDateTime.now());
	     
	     return ResponseEntity.ok(response);
	}
	

}
