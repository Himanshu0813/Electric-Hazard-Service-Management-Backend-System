package com.raj.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class RazorpayOrderResponseDTO {
	
	    private String orderId;

	    private Double amount;

	    private String currency;

	    private String status;

}
