package com.raj.integration.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.raj.dto.internal.BookingDTO;

@FeignClient(name = "BOOKING-SERVICE")
public interface BookingClient {

    @GetMapping("/bookings/{bookingId}")
    public BookingDTO getBookingById(
            @PathVariable Long bookingId);

}