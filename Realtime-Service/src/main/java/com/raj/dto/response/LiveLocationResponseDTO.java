package com.raj.dto.response;

import lombok.Data;

@Data
public class LiveLocationResponseDTO {

    private Long userId;

    private String role;

    private Double latitude;

    private Double longitude;
}