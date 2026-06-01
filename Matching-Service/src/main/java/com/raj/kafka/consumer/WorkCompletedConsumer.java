package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.enums.AssignmentStatus;
import com.raj.feign.BookingServiceClient;
import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.WorkCompletedEvent;
import com.raj.repository.AssignmentRepository;
import com.raj.service.lock.IAvailabilityLockService;

@Component
public class WorkCompletedConsumer {

    @Autowired
    private AssignmentRepository assignmentRepo;

    @Autowired
    private IAvailabilityLockService lockService;

    @Autowired
    private BookingServiceClient bookingClient;

    @KafkaListener(
            topics = KafkaTopics.WORK_COMPLETED,
            groupId = "matching-group")
    public void consume(
            WorkCompletedEvent event) {

        assignmentRepo
        .findByBookingId(
                event.getBookingId())

        .ifPresent(record -> {

            record.setStatus(
                    AssignmentStatus.COMPLETED);

            assignmentRepo.save(record);
        });

        bookingClient.updateBookingStatus(
                event.getBookingId(),
                AssignmentStatus.COMPLETED.name());

        lockService.unlockElectrician(
                event.getElectricianId());
    }
}