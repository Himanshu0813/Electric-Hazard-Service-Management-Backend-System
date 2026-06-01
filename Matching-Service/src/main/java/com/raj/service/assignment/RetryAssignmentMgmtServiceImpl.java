package com.raj.service.assignment;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.raj.dto.common.BookingDTO;
import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.dto.request.RetryRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;
import com.raj.dto.response.NearbyElectricianResponseDTO;
import com.raj.entity.RejectedAssignment;
import com.raj.exception.MatchingException;
import com.raj.feign.BookingServiceClient;
import com.raj.feign.RealtimeTrackingClient;
import com.raj.repository.RejectedAssignmentRepository;
import com.raj.util.MatchingConstants;

@Service
public class RetryAssignmentMgmtServiceImpl
        implements IRetryAssignmentService {

    @Autowired
    private RejectedAssignmentRepository rejectRepo;

    @Autowired
    private IAssignmentService assignmentService;

    @Autowired
    private BookingServiceClient bookingClient;

    @Autowired
    private RealtimeTrackingClient realtimeClient;

    @Override
    public AssignmentResponseDTO retryAssignment(RetryRequestDTO request) {

    	
        // =========================================
        // SAVE REJECTED ELECTRICIAN
        // =========================================
        RejectedAssignment rejected = new RejectedAssignment();
        rejected.setBookingId(request.getBookingId());
        rejected.setElectricianId(request.getRejectedElectricianId());
        rejectRepo.save(rejected);

        // =========================================
        // FETCH ALL REJECTED IDS
        // =========================================
        Set<Long> rejectedIds = rejectRepo.findByBookingId(request.getBookingId())
                .stream()
                .map(RejectedAssignment::getElectricianId)
                .collect(Collectors.toSet());

        // =========================================
        // FETCH BOOKING DETAILS
        // =========================================
        BookingDTO booking = bookingClient.getBookingById(request.getBookingId());

        if (booking == null) {
            throw new MatchingException("Booking not found");
        }
        
        if (booking.getCustomerLat() == null || booking.getCustomerLng() == null) {
            throw new MatchingException("Customer location missing for bookingId: " + booking.getBookingId());
        }

        // =========================================
        // GET NEARBY ELECTRICIANS
        // =========================================
        List<NearbyElectricianResponseDTO> nearbyElectricians =
                realtimeClient.findNearbyElectricians(
                        booking.getCustomerLat(),
                        booking.getCustomerLng(),
                        5.0
                );

        if (nearbyElectricians == null || nearbyElectricians.isEmpty()) {
            throw new MatchingException("No nearby electricians found");
        }

        // =========================================
        // REMOVE REJECTED ELECTRICIANS
        // =========================================
        List<NearbyElectricianResponseDTO> filteredList =
                nearbyElectricians.stream()
                        .filter(e -> !rejectedIds.contains(e.getElectricianId()))
                        .sorted((a, b) -> Double.compare(a.getDistance(), b.getDistance()))
                        .toList();

        if (filteredList.isEmpty()) {
            throw new MatchingException("No available electricians after filtering rejected ones");
        }

        // =========================================
        // PICK NEAREST AVAILABLE ELECTRICIAN
        // =========================================
        NearbyElectricianResponseDTO next = filteredList.get(0);

        // =========================================
        // CREATE ASSIGNMENT REQUEST
        // =========================================
        AssignmentRequestDTO assign = new AssignmentRequestDTO();
        assign.setBookingId(request.getBookingId());
        assign.setElectricianId(next.getElectricianId());

        // =========================================
        // ASSIGN ELECTRICIAN
        // =========================================
        AssignmentResponseDTO response =
                assignmentService.assignElectrician(assign);

        // =========================================
        // MARK AS RETRY FLOW
        // =========================================
        response.setAssignmentStatus(MatchingConstants.RETRY_STARTED);

        return response;
    }
}