package com.raj.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.entity.BookingEntity;
import com.raj.enums.BookingStatus;
import com.raj.kafka.events.MatchFoundEvent;
import com.raj.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MatchFoundConsumer {

    private final BookingRepository bookingRepo;

    @KafkaListener(
            topics = "match-found",
            groupId = "booking-group")
    public void consume(
            MatchFoundEvent event) {

        BookingEntity booking =
                bookingRepo.findById(
                        event.getBookingId())
                .orElseThrow();

        booking.setElectricianId(
                event.getElectricianId());

        booking.setStatus(
                BookingStatus.ASSIGNED);

        bookingRepo.save(booking);
    }
}