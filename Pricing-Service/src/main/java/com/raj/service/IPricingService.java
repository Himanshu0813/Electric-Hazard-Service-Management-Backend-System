package com.raj.service;

import com.raj.dto.PricingRequestDTO;
import com.raj.dto.PricingResponseDTO;

public interface IPricingService {

	public PricingResponseDTO calculatePrice(PricingRequestDTO request);
	
}
