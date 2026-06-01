package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.raj.dto.request.LocationUpdateRequestDTO;
import com.raj.service.location.ILocationService;

@RestController
@RequestMapping("/location")
public class LocationController {

    @Autowired
    private ILocationService locationService;

    @PostMapping("/update")
    public ResponseEntity<String> updateLocation(
            @RequestBody
            LocationUpdateRequestDTO dto) {

        locationService.updateLocation(dto);

        return ResponseEntity.ok(
                "Location updated");
    }
}