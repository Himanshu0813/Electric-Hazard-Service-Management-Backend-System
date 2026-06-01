package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.MatchingRequestDTO;
import com.raj.dto.response.MatchingResponseDTO;
import com.raj.service.matching.IMatchingService;

@RestController
@RequestMapping("/matching")
public class MatchingController {

    @Autowired
    private IMatchingService matchingService;

    @PostMapping("/find")
    public MatchingResponseDTO findMatch(
            @RequestBody MatchingRequestDTO request) {

        return matchingService.findNearestElectrician(request);
    }
}