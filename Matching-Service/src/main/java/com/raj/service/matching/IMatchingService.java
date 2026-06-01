package com.raj.service.matching;

import com.raj.dto.request.MatchingRequestDTO;
import com.raj.dto.response.MatchingResponseDTO;

public interface IMatchingService {

	public MatchingResponseDTO findNearestElectrician(MatchingRequestDTO request);
	
}
