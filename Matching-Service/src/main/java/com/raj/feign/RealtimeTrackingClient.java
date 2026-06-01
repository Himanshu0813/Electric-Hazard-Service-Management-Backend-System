package com.raj.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.raj.dto.response.NearbyElectricianResponseDTO;

@FeignClient(name = "REALTIME-SERVICE")
public interface RealtimeTrackingClient {

    @GetMapping("/tracking/nearby")
    List<NearbyElectricianResponseDTO>
    findNearbyElectricians(

            @RequestParam Double latitude,

            @RequestParam Double longitude,

            @RequestParam Double radius);
}