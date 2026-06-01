package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.LocationUpdateRequestDTO;
import com.raj.kafka.events.TrackingStartedEvent;
import com.raj.kafka.events.TrackingStoppedEvent;
import com.raj.kafka.producer.TrackingProducer;
import com.raj.service.tracking.IRealtimeTrackingService;

@RestController
@RequestMapping("/tracking")
public class TrackingController {

    @Autowired
    private IRealtimeTrackingService
            trackingService;
    
    @Autowired
    private TrackingProducer producer;

    @PostMapping("/live")
    public ResponseEntity<String>
    sendLiveLocation(

            @RequestBody
            LocationUpdateRequestDTO dto) {

        trackingService
                .sendLiveLocation(dto);

        return ResponseEntity.ok(
                "Live location pushed");
    }
    
    // =========================
    // START TRACKING
    // =========================
    @PostMapping("/start")
    public String startTracking(@RequestBody TrackingStartedEvent event) {

        producer.sendTrackingStarted(event);

        return "Tracking STARTED event sent to Kafka";
    }
    
 // =========================
    // STOP TRACKING
    // =========================
    @PostMapping("/stop")
    public String stopTracking(@RequestBody TrackingStoppedEvent event) {

        producer.sendTrackingStopped(event);

        return "Tracking STOPPED event sent to Kafka";
    }
    
    
}