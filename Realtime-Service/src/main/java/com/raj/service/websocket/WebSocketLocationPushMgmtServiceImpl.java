package com.raj.service.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import com.raj.dto.request.LocationUpdateRequestDTO;
import com.raj.websocket.SocketTopics;

@Service
public class WebSocketLocationPushMgmtServiceImpl
        implements ILocationPushService {

    @Autowired
    private SimpMessagingTemplate template;

    @Override
    public void pushLocation(
            LocationUpdateRequestDTO dto) {

        template.convertAndSend(

                SocketTopics.TRACKING_TOPIC
                + dto.getBookingId(),

                dto);
    }
}