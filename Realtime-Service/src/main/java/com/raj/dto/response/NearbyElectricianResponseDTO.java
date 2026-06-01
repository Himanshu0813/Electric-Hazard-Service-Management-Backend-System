package com.raj.dto.response;

import lombok.Data;

@Data
public class NearbyElectricianResponseDTO {

    private Long electricianId;

    private Double latitude;

    private Double longitude;

    private Double distance;
}