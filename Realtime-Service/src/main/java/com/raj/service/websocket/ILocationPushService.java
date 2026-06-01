package com.raj.service.websocket;

import com.raj.dto.request.LocationUpdateRequestDTO;

public interface ILocationPushService {

    public void pushLocation(
            LocationUpdateRequestDTO dto);
}