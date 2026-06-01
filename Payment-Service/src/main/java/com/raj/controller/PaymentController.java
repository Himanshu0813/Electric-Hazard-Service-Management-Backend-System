package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.RazorpayOrderRequestDTO;
import com.raj.dto.response.PaymentResponseDTO;
import com.raj.dto.response.RazorpayOrderResponseDTO;
import com.raj.service.IPaymentService;
import com.raj.service.IRazorpayService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	@Autowired
	private  IPaymentService paymentService;
   
	@Autowired
	private IRazorpayService razorpayService;
	
	@PostMapping("/create/{bookingId}")
	public PaymentResponseDTO createPayment(@PathVariable Long bookingId) {
		return paymentService.createPayment(bookingId);
	}
	
	  @GetMapping("/{bookingId}")
	    public PaymentResponseDTO getPayment(
	            @PathVariable Long bookingId) {

	        return paymentService.getPayment(bookingId);
	    }
	
	
	@PostMapping("create-order")
	public RazorpayOrderResponseDTO createOrder(@RequestBody RazorpayOrderRequestDTO request) throws Exception {
	
	  return razorpayService.createOrder(request);
	}
	
}
