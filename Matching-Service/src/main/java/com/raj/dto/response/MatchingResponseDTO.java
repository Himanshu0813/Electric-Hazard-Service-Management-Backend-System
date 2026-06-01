package com.raj.dto.response;

import lombok.Data;

@Data
public class MatchingResponseDTO {
	
	private Long bookingId;
    private Long electricianId;
    private Double distance;
    private String status;

}
