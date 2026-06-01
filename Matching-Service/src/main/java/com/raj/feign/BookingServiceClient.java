package com.raj.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.raj.dto.common.BookingDTO;

@FeignClient(name = "BOOKING-SERVICE")
public interface BookingServiceClient {

    @PutMapping("/bookings/status/{bookingId}")
    public String updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam String status);
    
    @GetMapping("/bookings/{id}")
    BookingDTO getBookingById(
            @PathVariable("id") Long id);
    
    @PutMapping("/bookings/assign")
    String assignElectrician(
            @RequestParam Long bookingId,
            @RequestParam Long electricianId);
    
    
}
