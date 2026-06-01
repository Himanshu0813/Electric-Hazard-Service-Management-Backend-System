package com.raj.validator;

import org.springframework.stereotype.Component;

import com.raj.dto.PricingRequestDTO;
import com.raj.exception.InvalidPricingException;

@Component
public class PricingValidator {

    public void validate(PricingRequestDTO request) {
    	
    	if (request.getBookingId() == null) {
            throw new InvalidPricingException("BookingId is required");
        }
    	

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new InvalidPricingException("No services selected");
        }
    }
}

/*
PRICING-SERVICE:
===================

package com.raj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class PricingServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(PricingServiceApplication.class, args);
	}

}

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
	public ResponseEntity<PricingResponseDTO> calculate(@RequestBody PricingRequestDTO request){
		return ResponseEntity.ok(pricingService.calculatePrice(request));
	}
	
}


package com.raj.dto;

import java.util.List;

import lombok.Data;

@Data
public class PricingRequestDTO {

	private Long bookingId;
	private Long customerId;
	private Long electricianId;
	
	 private List<ServiceItemDTO> items;
	
}

package com.raj.dto;

import java.util.List;

import lombok.Data;

@Data
public class PricingResponseDTO {

	private Long bookingId;

    private Double totalAmount;

    private List<String> breakdown;
	
}


package com.raj.dto;

import com.raj.enums.PricingType;

import lombok.Data;

@Data
public class ServiceItemDTO {

	private String serviceName;
	private PricingType pricingType;
	
	//for fixed
	private Double fixedPrice;
	
	// for HOURLY
    private Double hours;
    private Double ratePerHour;

    // for PART
    private Integer quantity;
    private Double pricePerUnit;
	
}


package com.raj.entity;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class BaseEntity {
	
	 private LocalDateTime createdAt;
	 private LocalDateTime updatedAt;

}

package com.raj.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.web.bind.annotation.RequestMapping;

import com.raj.enums.PricingType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@Entity
@Table(name = "PRICE_CATALOG")
@Data
@RequestMapping
@AllArgsConstructor
@NoArgsConstructor
public class PriceCatalog {
	
	@SequenceGenerator(name = "price_seq_gen", sequenceName = "PRICE_SEQ", initialValue = 1, allocationSize = 1)
	@GeneratedValue(generator = "price_seq_gen", strategy = GenerationType.SEQUENCE)
	@Id
	private Long id;

	@NonNull
	private String serviceName;
	
	@Enumerated(EnumType.STRING)
	private PricingType pricingType;
	
	private Double basePrice;

    private Double ratePerHour;

    private Double pricePerUnit;
	
	
	
	
}

package com.raj.enums;

public enum PricingType {

	FIXED,
	HOURLY,
	PART
	
}


package com.raj.enums;

public enum ServiceCategory {
	
	INSTALLATION,
	REPAIR,
	MAINTENANCE

}


package com.raj.exception;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PricingException.class)
    public ResponseEntity<?> handlePricingException(PricingException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
    
    @ExceptionHandler(InvalidPricingException.class)
    public ResponseEntity<?> handleInvalidPricingException(InvalidPricingException ex) {
        return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
    }
}

package com.raj.exception;

public class InvalidPricingException extends RuntimeException {

    public InvalidPricingException(String message) {
        super(message);
    }
}


package com.raj.exception;

public class PricingException extends RuntimeException {

    public PricingException(String message) {
        super(message);
    }
}

package com.raj.integration.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "BOOKING-SERVICE")
public interface BookingClient {

    @PostMapping("/booking/update-price/{id}")
    public void updatePrice(@PathVariable("id") Long id, @RequestBody Double amount);
}


package com.raj.integration.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "USER-SERVICE")
public interface UserClient {

	@GetMapping("/users/id/{id}")
	public Object  getUser(@PathVariable Long id);
	
}


package com.raj.repository;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.raj.entity.PriceCatalog;

@Repository
public interface PriceCatalogRepository {

	public Optional<PriceCatalog> findByServiceName(String serviceName);
	
}

package com.raj.service;

import com.raj.dto.PricingRequestDTO;
import com.raj.dto.PricingResponseDTO;

public interface IPricingService {

	public PricingResponseDTO calculatePrice(PricingRequestDTO request);
	
}



package com.raj.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.PricingRequestDTO;
import com.raj.dto.PricingResponseDTO;
import com.raj.dto.ServiceItemDTO;
import com.raj.exception.PricingException;
import com.raj.integration.feign.BookingClient;
import com.raj.strategy.PricingStrategy;
import com.raj.strategy.PricingStrategyFactory;
import com.raj.validator.PricingValidator;

@Service
public class PricingMgmtServiceImpl implements IPricingService{

	@Autowired
	private PricingStrategyFactory factory;
	
	@Autowired
	private PricingValidator validator;
	
	@Autowired
	private BookingClient bookingClient;
	
	
	
	@Override
	public PricingResponseDTO calculatePrice(PricingRequestDTO request) {
		
		validator.validate(request);
		
		double total = 0;
		List<String> breakdown = new ArrayList<>();
		
		for(ServiceItemDTO item : request.getItems()) {
			
			PricingStrategy strategy = factory.getStrategy(item.getPricingType());
			
			if(strategy == null) {
				throw new PricingException("Invalid pricing type: "+item.getPricingType());
			}
			
			double amount = strategy.calculate(item);
			total += amount;
			
			breakdown.add(item.getServiceName() + " = ₹"+ amount);
		
		}
		
		//prepare response
		PricingResponseDTO response = new PricingResponseDTO();
		response.setBookingId(request.getBookingId());
		response.setTotalAmount(total);
		response.setBreakdown(breakdown);
		
		  // CALL BOOKING SERVICE (SYNC)
        try {
            //bookingClient.updatePrice(request.getBookingId(), total);
        } catch (Exception ex) {
            throw new PricingException("Failed to update booking price: " + ex.getMessage());
        }

        return response;
	}


	
	
}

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

 package com.raj.strategy;

import com.raj.dto.ServiceItemDTO;

public interface PricingStrategy {
	
	 public double calculate(ServiceItemDTO item);
	 
	}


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
 

package com.raj.util;

import com.raj.exception.InvalidPricingException;

public class ValidationUtil {

	public static void validatePositive(Double value, String field) {
		if(value == null || value <= 0) {
			throw new InvalidPricingException(field+" must be positive");
		}
	}
	
}


package com.raj.validator;

import org.springframework.stereotype.Component;

import com.raj.dto.PricingRequestDTO;
import com.raj.exception.InvalidPricingException;

@Component
public class PricingValidator {

    public void validate(PricingRequestDTO request) {
    	
    	if (request.getBookingId() == null) {
            throw new InvalidPricingException("BookingId is required");
        }
    	

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new InvalidPricingException("No services selected");
        }
    }
}*/
