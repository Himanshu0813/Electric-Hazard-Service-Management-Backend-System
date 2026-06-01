package com.raj.util;

import com.raj.exception.InvalidPricingException;

public class ValidationUtil {

	public static void validatePositive(Double value, String field) {
		if(value == null || value <= 0) {
			throw new InvalidPricingException(field+" must be positive");
		}
	}
	
}
