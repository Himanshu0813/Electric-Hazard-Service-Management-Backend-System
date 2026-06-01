package com.raj.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.raj.dto.pricing.PricingRequestDTO;
import com.raj.dto.pricing.PricingResponseDTO;

@FeignClient(name = "PRICING-SERVICE")
public interface PricingClient {

    @PostMapping("/pricing/calculate")
    public PricingResponseDTO calculatePrice(
            @RequestBody PricingRequestDTO request
    );
}