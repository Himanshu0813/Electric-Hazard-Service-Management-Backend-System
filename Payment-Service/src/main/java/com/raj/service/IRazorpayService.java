package com.raj.service;

import com.raj.dto.request.RazorpayOrderRequestDTO;
import com.raj.dto.response.RazorpayOrderResponseDTO;

public interface IRazorpayService {
	
	public RazorpayOrderResponseDTO createOrder(RazorpayOrderRequestDTO request) throws Exception;

}
