package com.raj.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.raj.constants.PaymentConstants;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<?> handlePaymentNotFound(PaymentNotFoundException e){
		
		Map<String, Object> error = new HashMap<>();
		error.put("Timestamp", LocalDateTime.now());
		error.put("Error", PaymentConstants.PAYMENT_NOT_FOUND);
		error.put("Message", e.getMessage());
		error.put("Status", HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
		
	}
	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<?> handleGenericException(Exception e) {

	        Map<String, Object> error = new HashMap<>();
	        error.put("Timestamp", LocalDateTime.now());
	        error.put("Error", "INTERNAL_SERVER_ERROR");
	        error.put("Message", e.getMessage());
	        error.put("Status", HttpStatus.INTERNAL_SERVER_ERROR.value());

	        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
 
}
