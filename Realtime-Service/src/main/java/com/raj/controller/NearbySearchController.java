package com.raj.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.raj.dto.response.NearbyElectricianResponseDTO;
import com.raj.service.search.INearbySearchService;

@RestController
@RequestMapping("/tracking")
public class NearbySearchController {

    @Autowired
    private INearbySearchService searchService;

    @GetMapping("/nearby")
    public List<NearbyElectricianResponseDTO>
    findNearbyElectricians(

            @RequestParam Double latitude,

            @RequestParam Double longitude,

            @RequestParam Double radius) {

        return searchService
                .findNearbyElectricians(
                        latitude,
                        longitude,
                        radius);
    }
}