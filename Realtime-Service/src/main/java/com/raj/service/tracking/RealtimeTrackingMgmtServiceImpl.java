package com.raj.service.tracking;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.request.LocationUpdateRequestDTO;
import com.raj.service.websocket.ILocationPushService;

@Service
public class RealtimeTrackingMgmtServiceImpl
        implements IRealtimeTrackingService {

    @Autowired
    private ILocationPushService pushService;

    @Override
    public void sendLiveLocation(
            LocationUpdateRequestDTO dto) {

        pushService.pushLocation(dto);
    }
}