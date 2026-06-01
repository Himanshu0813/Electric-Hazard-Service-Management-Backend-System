package com.raj.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.raj.dto.BookingRequestDTO;
import com.raj.dto.BookingResponseDTO;
import com.raj.service.IBookingService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final IBookingService bookingService;

    @PostMapping
    public BookingResponseDTO createBooking(
            @RequestBody BookingRequestDTO dto) {

        return bookingService.createBooking(dto);
    }

    @GetMapping
    public List<BookingResponseDTO>
    getAllBookings() {

        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingResponseDTO
    getBookingById(
            @PathVariable Long id) {

        return bookingService.getBookingById(id);
    }

    @PutMapping("/{id}/cancel")
    public String cancelBooking(
            @PathVariable Long id) {

        return bookingService.cancelBooking(id);
    }

    @PutMapping("/update-price/{bookingId}")
    public String updateBookingPrice(
            @PathVariable Long bookingId,
            @RequestParam Double amount) {

        bookingService.updateBookingPrice(
                bookingId,
                amount);
        
        return "Price Updated: "+amount;
    }
    
    
    @PutMapping("/assign")
    public String assignElectrician(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId) {

        bookingService.assignElectrician(
                bookingId,
                electricianId);

        return "Electrician Assigned";
    }
}