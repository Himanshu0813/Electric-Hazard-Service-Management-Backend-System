package com.raj.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(TrackingException.class)
	public ResponseEntity<String> handleRealtime(TrackingException e){
		return new ResponseEntity<String>(e.getMessage(), HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleGeneric(Exception e){
		return new ResponseEntity<String>("Error: " +e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		
	}
	
}
