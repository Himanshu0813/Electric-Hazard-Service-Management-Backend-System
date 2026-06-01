package com.raj.strategy;

import java.util.EnumMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.raj.enums.PricingType;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

@Component
public class PricingStrategyFactory {

	  @Autowired
	  private  FixedPricing fixedPricing;
	  
	  @Autowired
	  private  HourlyPricing hourlyPricing;
	  
	  @Autowired
	  private  PartPricing partPricing;
	
	  private Map<PricingType, PricingStrategy> strategyMap = new EnumMap<>(PricingType.class); 
	  
	  @PostConstruct
	  public void init() {
		  strategyMap.put(PricingType.FIXED, fixedPricing);
		  strategyMap.put(PricingType.HOURLY, hourlyPricing);
		  strategyMap.put(PricingType.PART, partPricing);
	  }
	  
	  public PricingStrategy getStrategy(PricingType type) {
		  return strategyMap.get(type);
	  }
}
