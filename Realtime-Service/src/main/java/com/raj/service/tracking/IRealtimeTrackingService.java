package com.raj.service.tracking;

import com.raj.dto.request.LocationUpdateRequestDTO;

public interface IRealtimeTrackingService {

    public void sendLiveLocation(
            LocationUpdateRequestDTO dto);
}