package com.raj.strategy;

import org.springframework.stereotype.Component;

import com.raj.dto.ServiceItemDTO;
import com.raj.util.ValidationUtil;

@Component
public class FixedPricing implements PricingStrategy{

	@Override
	public double calculate(ServiceItemDTO item) {
		
		ValidationUtil.validatePositive(item.getFixedPrice(), "Fixed Price");
		
		return item.getFixedPrice();
	}

}
