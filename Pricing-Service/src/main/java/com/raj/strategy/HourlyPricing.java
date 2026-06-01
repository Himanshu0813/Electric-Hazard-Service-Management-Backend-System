package com.raj.strategy;

import org.springframework.stereotype.Component;

import com.raj.dto.ServiceItemDTO;
import com.raj.util.ValidationUtil;

@Component
public class HourlyPricing implements PricingStrategy{

	@Override
	public double calculate(ServiceItemDTO item) {
		
		ValidationUtil.validatePositive(item.getHours(), "Hours");
		ValidationUtil.validatePositive(item.getRatePerHour(), "Rate per hour");

		
		return item.getHours() * item.getRatePerHour();
		
	}

}
