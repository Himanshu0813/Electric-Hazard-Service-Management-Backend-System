package com.raj.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PricingException.class)
    public ResponseEntity<?> handlePricingException(PricingException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
    
    @ExceptionHandler(InvalidPricingException.class)
    public ResponseEntity<?> handleInvalidPricingException(InvalidPricingException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}
