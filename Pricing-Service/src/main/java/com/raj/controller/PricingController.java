package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.PricingRequestDTO;
import com.raj.dto.PricingResponseDTO;
import com.raj.service.IPricingService;

@RestController
@RequestMapping("/pricing")
public class PricingController {

	@Autowired
    private IPricingService pricingService;

    @PostMapping("/calculate")
    public ResponseEntity<PricingResponseDTO>
    calculatePrice(
            @RequestBody
            PricingRequestDTO request) {

        return ResponseEntity.ok(
                pricingService.calculatePrice(
                        request
                )
        );
    }
}