package com.raj.strategy;

import org.springframework.stereotype.Component;

import com.raj.dto.ServiceItemDTO;
import com.raj.exception.InvalidPricingException;
import com.raj.util.ValidationUtil;

@Component
public class PartPricing implements PricingStrategy{

	@Override
	public double calculate(ServiceItemDTO item) {
		
		if(item.getQuantity() == null || item.getQuantity() <= 0) {
			throw new InvalidPricingException("Quantity must be positive");
		}
		
		ValidationUtil.validatePositive(item.getPricePerUnit(), "Price per unit");
		
		return item.getQuantity() * item.getPricePerUnit();
		
	}
	
	

}
