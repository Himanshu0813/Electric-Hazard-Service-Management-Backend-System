package com.raj.service.location;

import com.raj.dto.request.LocationUpdateRequestDTO;

public interface ILocationService {

    public void updateLocation(
            LocationUpdateRequestDTO dto);
}