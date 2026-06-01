package com.raj.service;

import java.util.List;

import com.raj.dto.BookingRequestDTO;
import com.raj.dto.BookingResponseDTO;

public interface IBookingService {

	 public BookingResponseDTO createBooking(BookingRequestDTO dto);
    
	 public List<BookingResponseDTO> getAllBookings();

    public BookingResponseDTO getBookingById(Long id);

    public String cancelBooking(Long bookingId);
    
    public void updateBookingPrice(Long bookingId, Double amount);
    
    void assignElectrician(
            Long bookingId,
            Long electricianId);
    
}