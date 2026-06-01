package com.raj.strategy;

import com.raj.dto.ServiceItemDTO;

public interface PricingStrategy {
	
	 public double calculate(ServiceItemDTO item);
	 
	}

