package com.raj.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RefundRequestDTO {
	
	 private Long paymentId;

	    private Double refundAmount;

	    private String reason;


}
