package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.enums.AssignmentStatus;
import com.raj.feign.BookingServiceClient;
import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.AssignmentAcceptedEvent;
import com.raj.repository.AssignmentRepository;

@Component
public class ElectricianAcceptedConsumer {

    @Autowired
    private AssignmentRepository assignmentRepo;

    @Autowired
    private BookingServiceClient bookingClient;

    @KafkaListener(
            topics = KafkaTopics.ASSIGNMENT_ACCEPTED,
            groupId = "matching-group")
    public void consume(
            AssignmentAcceptedEvent event) {

        assignmentRepo
        .findByBookingId(
                event.getBookingId())

        .ifPresent(record -> {

            record.setStatus(
                    AssignmentStatus.ACCEPTED);

            assignmentRepo.save(record);
        });

        bookingClient.updateBookingStatus(
                event.getBookingId(),
                AssignmentStatus.ACCEPTED.name());
    }
}