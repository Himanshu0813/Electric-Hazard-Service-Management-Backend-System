package com.raj.service;

import com.raj.dto.response.PaymentResponseDTO;
import com.raj.payment.events.PaymentRequestEvent;

public interface IPaymentService {
	
	public PaymentResponseDTO createPayment(Long bookingId);

   public   PaymentResponseDTO getPayment(Long bookingId);
   
   public void processPayment( PaymentRequestEvent event);


}
