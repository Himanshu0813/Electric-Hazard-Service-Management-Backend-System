package com.raj.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.PricingRequestDTO;
import com.raj.dto.PricingResponseDTO;
import com.raj.dto.ServiceItemDTO;
import com.raj.exception.PricingException;
import com.raj.strategy.PricingStrategy;
import com.raj.strategy.PricingStrategyFactory;
import com.raj.validator.PricingValidator;

import lombok.RequiredArgsConstructor;

@Service
public class PricingMgmtServiceImpl
        implements IPricingService {

	@Autowired
    private  PricingStrategyFactory factory;

	@Autowired
    private PricingValidator validator;

    @Override
    public PricingResponseDTO calculatePrice(
            PricingRequestDTO request) {

        // =========================
        // VALIDATION
        // =========================

        validator.validate(request);

        // =========================
        // PRICE CALCULATION
        // =========================

        double total = 0;

        List<String> breakdown =
                new ArrayList<>();

        for(ServiceItemDTO item :
                request.getItems()) {

            PricingStrategy strategy =
                    factory.getStrategy(
                            item.getPricingType());

            if(strategy == null) {

                throw new PricingException(
                        "Invalid pricing type : "
                        + item.getPricingType());
            }

            double amount =
                    strategy.calculate(item);

            total += amount;

            breakdown.add(
                    item.getServiceName()
                    + " = ₹"
                    + amount
            );
        }

        // =========================
        // RESPONSE
        // =========================

        PricingResponseDTO response =
                new PricingResponseDTO();

        response.setBookingId(
                request.getBookingId());

        response.setTotalAmount(
                total);

        response.setBreakdown(
                breakdown);

        return response;
    }
}