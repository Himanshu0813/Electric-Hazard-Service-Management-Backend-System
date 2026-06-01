package com.raj.dto.request;

import lombok.Data;

@Data
public class RetryRequestDTO {
	
	private Long bookingId;

    private Long rejectedElectricianId;

}
