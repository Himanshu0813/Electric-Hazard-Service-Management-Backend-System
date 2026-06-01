package com.raj.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.entity.BookingEntity;
import com.raj.enums.BookingStatus;
import com.raj.kafka.events.MatchFoundEvent;
import com.raj.kafka.events.WorkStartedEvent;
import com.raj.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class WorkStartedConsumer {

    private final BookingRepository bookingRepo;

    @KafkaListener(
            topics = "work-started",
            groupId = "booking-group")
    public void consume(
            WorkStartedEvent event) {

        BookingEntity booking =
                bookingRepo.findById(
                        event.getBookingId())
                .orElseThrow();

        booking.setStatus(
                BookingStatus.IN_PROGRESS);

        bookingRepo.save(booking);
    }
}