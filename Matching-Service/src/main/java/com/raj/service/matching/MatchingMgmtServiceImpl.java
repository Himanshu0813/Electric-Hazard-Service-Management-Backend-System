package com.raj.service.matching;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.request.MatchingRequestDTO;
import com.raj.dto.response.MatchingResponseDTO;
import com.raj.dto.response.NearbyElectricianResponseDTO;
import com.raj.entity.MatchRecord;
import com.raj.exception.MatchingException;
import com.raj.feign.RealtimeTrackingClient;
import com.raj.kafka.events.MatchFoundEvent;
import com.raj.kafka.producer.MatchFoundProducer;
import com.raj.repository.MatchRecordRepository;

@Service
public class MatchingMgmtServiceImpl implements IMatchingService {

    @Autowired
    private RealtimeTrackingClient realtimeClient;

    @Autowired
    private MatchRecordRepository matchRepo;

    @Autowired
    private MatchFoundProducer matchProducer;

    @Override
    public MatchingResponseDTO findNearestElectrician(MatchingRequestDTO request) {

        List<NearbyElectricianResponseDTO> nearby =
                realtimeClient.findNearbyElectricians(
                        request.getCustomerLat(),
                        request.getCustomerLng(),
                        5.0
                );

        if (nearby == null || nearby.isEmpty()) {
            throw new MatchingException("No nearby electricians found");
        }

        nearby.sort((a, b) ->
                Double.compare(a.getDistance(), b.getDistance()));

        NearbyElectricianResponseDTO selected = nearby.get(0);

        // SAVE MATCH ONLY
        MatchRecord record = new MatchRecord();
        record.setBookingId(request.getBookingId());
        record.setElectricianId(selected.getElectricianId());
        record.setDistance(selected.getDistance());
        matchRepo.save(record);

        // SEND EVENT ONLY (NO ASSIGNMENT HERE)
        MatchFoundEvent event = new MatchFoundEvent();
        event.setBookingId(request.getBookingId());
        event.setElectricianId(selected.getElectricianId());

        matchProducer.sendMatchFound(event);

        MatchingResponseDTO response = new MatchingResponseDTO();
        response.setBookingId(request.getBookingId());
        response.setElectricianId(selected.getElectricianId());
        response.setDistance(selected.getDistance());
        response.setStatus("MATCH_FOUND");

        return response;
    }
}