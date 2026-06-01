package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.AssignmentRequestDTO;
import com.raj.dto.response.AssignmentResponseDTO;
import com.raj.service.assignment.IAssignmentService;

@RestController
@RequestMapping("/assignment")
public class AssignmentController {

    @Autowired
    private IAssignmentService assignmentService;

   
    // =====================================
    // ASSIGN ELECTRICIAN
    // =====================================

    @PostMapping("/assign")
    public AssignmentResponseDTO assign(
            @RequestBody AssignmentRequestDTO request) {

        return assignmentService.assignElectrician(request);
    }

    // =====================================
    // ACCEPT ASSIGNMENT
    // =====================================

    @PutMapping("/accept")
    public String acceptAssignment(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId) {

        assignmentService.acceptAssignment(
                bookingId,
                electricianId);

        return "Assignment Accepted";
    }

    // =====================================
    // REJECT ASSIGNMENT
    // =====================================

    @PutMapping("/reject")
    public String rejectAssignment(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId) {

        assignmentService.rejectAssignment(
                bookingId,
                electricianId);

        return "Assignment Rejected";
    }

    // =====================================
    // START WORK
    // =====================================

    @PutMapping("/start-work")
    public String startWork(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId) {

        assignmentService.startWork(
                bookingId,
                electricianId);

        return "Work Started";
    }

    // =====================================
    // COMPLETE WORK
    // =====================================

    @PutMapping("/complete-work")
    public String completeWork(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId) {

        assignmentService.completeWork(
                bookingId,
                electricianId);

        return "Work Completed";
    }
}