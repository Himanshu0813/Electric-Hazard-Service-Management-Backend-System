package com.raj.kafka.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.raj.dto.request.RetryRequestDTO;
import com.raj.enums.AssignmentStatus;
import com.raj.kafka.KafkaTopics;
import com.raj.kafka.events.AssignmentRejectedEvent;
import com.raj.repository.AssignmentRepository;
import com.raj.service.assignment.IRetryAssignmentService;
import com.raj.service.lock.IAvailabilityLockService;

@Component
public class ElectricianRejectedConsumer {

    @Autowired
    private AssignmentRepository assignmentRepo;

    @Autowired
    private IRetryAssignmentService retryService;

    @Autowired
    private IAvailabilityLockService lockService;

    @KafkaListener(
            topics = KafkaTopics.ASSIGNMENT_REJECTED,
            groupId = "matching-group")
    public void consume(
            AssignmentRejectedEvent event) {
    	
    	System.out.println(
                "REJECT EVENT RECEIVED : "
                        + event.getBookingId());

        assignmentRepo
        .findByBookingId(
                event.getBookingId())

        .ifPresent(record -> {

            record.setStatus(
                    AssignmentStatus.REJECTED);

            assignmentRepo.save(record);
        });

        // UNLOCK ELECTRICIAN

        lockService.unlockElectrician(
                event.getElectricianId());

        // RETRY MATCHING

        RetryRequestDTO retry =
                new RetryRequestDTO();

        retry.setBookingId(
                event.getBookingId());

        retry.setRejectedElectricianId(
                event.getElectricianId());

        retryService.retryAssignment(retry);
    }
}