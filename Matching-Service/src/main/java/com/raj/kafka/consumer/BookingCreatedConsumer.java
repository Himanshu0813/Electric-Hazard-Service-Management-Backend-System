package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.raj.dto.request.MatchingRequestDTO;
import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.BookingCreatedEvent;
import com.raj.service.matching.IMatchingService;

@Service
public class BookingCreatedConsumer {

    @Autowired
    private IMatchingService matchingService;

    @KafkaListener( topics = KafkaTopics.BOOKING_CREATED, groupId = "matching-group")
    public void consume(BookingCreatedEvent event) {

        MatchingRequestDTO request = new MatchingRequestDTO();

        request.setBookingId(event.getBookingId());
        request.setCustomerId(event.getCustomerId());
         request.setCustomerLat(event.getCustomerLat());
         request.setCustomerLng(event.getCustomerLng());
        matchingService.findNearestElectrician(request);
        
    }
}