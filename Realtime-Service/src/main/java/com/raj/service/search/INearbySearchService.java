package com.raj.service.search;

import java.util.List;

import com.raj.dto.response.NearbyElectricianResponseDTO;

public interface INearbySearchService {

    public List<NearbyElectricianResponseDTO>
    findNearbyElectricians(
            Double latitude,
            Double longitude,
            Double radius);
}
