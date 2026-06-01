package com.raj.service.assignment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;
import com.raj.entity.AssignmentRecord;
import com.raj.enums.AssignmentStatus;
import com.raj.feign.BookingServiceClient;
import com.raj.kafka.events.AssignmentAcceptedEvent;
import com.raj.kafka.events.AssignmentRejectedEvent;
import com.raj.kafka.events.WorkCompletedEvent;
import com.raj.kafka.events.WorkStartedEvent;
import com.raj.kafka.producer.AssignmentEventProducer;
import com.raj.kafka.producer.MatchFoundProducer;
import com.raj.kafka.producer.WorkStatusProducer;
import com.raj.repository.AssignmentRepository;
import com.raj.service.lock.IAvailabilityLockService;

@Service
public class AssignmentMgmtServiceImpl implements IAssignmentService {
	
	
    @Autowired
    private AssignmentRepository assignmentRepo;

    @Autowired
    private BookingServiceClient bookingClient;

    @Autowired
    private AssignmentEventProducer assignmentProducer;
    
    @Autowired
    private MatchFoundProducer matchProducer;

    @Autowired
    private WorkStatusProducer workProducer;

    @Autowired
    private IAvailabilityLockService lockService;

    // =====================================
    // ASSIGN ELECTRICIAN
    // =====================================

    @Override
    public AssignmentResponseDTO assignElectrician(AssignmentRequestDTO request) {

        // LOCK ELECTRICIAN HERE (OK TO KEEP HERE)
        boolean locked = lockService.lockElectrician(request.getElectricianId());

        if (!locked) {
            throw new RuntimeException("Electrician busy");
        }

        AssignmentRecord record = new AssignmentRecord();
        record.setBookingId(request.getBookingId());
        record.setElectricianId(request.getElectricianId());
        record.setStatus(AssignmentStatus.PENDING);

        assignmentRepo.save(record);

        bookingClient.assignElectrician(
                request.getBookingId(),
                request.getElectricianId()
        );

        bookingClient.updateBookingStatus(
                request.getBookingId(),
                AssignmentStatus.PENDING.name()
        );

        AssignmentResponseDTO response = new AssignmentResponseDTO();
        response.setBookingId(request.getBookingId());
        response.setElectricianId(request.getElectricianId());
        response.setAssignmentStatus(AssignmentStatus.PENDING.name());

        return response;
    }

    // =====================================
    // ACCEPT ASSIGNMENT
    // =====================================

    @Override
    public void acceptAssignment(
            Long bookingId,
            Long electricianId) {

        AssignmentAcceptedEvent event =
                new AssignmentAcceptedEvent();

        event.setBookingId(bookingId);
        event.setElectricianId(electricianId);

        assignmentProducer
                .sendAssignmentAccepted(event);
    }

    // =====================================
    // REJECT ASSIGNMENT
    // =====================================

    @Override
    public void rejectAssignment(
            Long bookingId,
            Long electricianId) {
    	
    	System.out.println("INSIDE rejectAssignment()");

        AssignmentRejectedEvent event =
                new AssignmentRejectedEvent();

        event.setBookingId(bookingId);
        event.setElectricianId(electricianId);

        assignmentProducer
                .sendAssignmentRejected(event);
    }

    // =====================================
    // START WORK
    // =====================================

    @Override
    public void startWork(
            Long bookingId,
            Long electricianId) {

        WorkStartedEvent event =
                new WorkStartedEvent();

        event.setBookingId(bookingId);
        event.setElectricianId(electricianId);

        workProducer
                .sendWorkStarted(event);
    }

    // =====================================
    // COMPLETE WORK
    // =====================================

    @Override
    public void completeWork(
            Long bookingId,
            Long electricianId) {

        WorkCompletedEvent event =
                new WorkCompletedEvent();

        event.setBookingId(bookingId);
        event.setElectricianId(electricianId);

        workProducer
                .sendWorkCompleted(event);
    }
}