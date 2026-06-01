package com.raj.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.raj.dto.BookingRequestDTO;
import com.raj.dto.BookingResponseDTO;
import com.raj.dto.pricing.PricingRequestDTO;
import com.raj.dto.pricing.PricingResponseDTO;
import com.raj.entity.BookingEntity;
import com.raj.enums.BookingStatus;
import com.raj.exception.BookingNotFoundException;
import com.raj.feign.PricingClient;
import com.raj.kafka.events.BookingCreatedEvent;
import com.raj.kafka.kafkaTopics.KafkaTopics;
import com.raj.kafka.producer.BookingEventProducer;
import com.raj.repository.BookingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingMgmtServiceImpl
        implements IBookingService {

    private final BookingRepository bookingRepo;

    private final BookingEventProducer producer;

    private final PricingClient pricingClient;

    @Override
    public BookingResponseDTO createBooking(
            BookingRequestDTO dto) {

        // =========================
        // SAVE BOOKING
        // =========================

        BookingEntity entity =
                new BookingEntity();

        BeanUtils.copyProperties(
                dto,
                entity);

        entity.setStatus(
                BookingStatus.CREATED);

        BookingEntity saved =
                bookingRepo.save(entity);

        // =========================
        // CALL PRICING SERVICE
        // =========================

        PricingRequestDTO pricingRequest =
                new PricingRequestDTO();

        pricingRequest.setBookingId(
                saved.getBookingId());

        pricingRequest.setItems(
                dto.getItems());

        PricingResponseDTO pricingResponse =
                pricingClient.calculatePrice(
                        pricingRequest);

        // =========================
        // STORE TOTAL AMOUNT
        // =========================

        saved.setTotalAmount(
                pricingResponse.getTotalAmount());

        bookingRepo.save(saved);

        // =========================
        // KAFKA EVENT
        // =========================

        BookingCreatedEvent event =
                new BookingCreatedEvent();

        event.setBookingId(
                saved.getBookingId());

        event.setCustomerId(
                saved.getCustomerId());

        event.setCustomerLat(
                saved.getCustomerLat());

        event.setCustomerLng(
                saved.getCustomerLng());

        producer.send(
                KafkaTopics.BOOKING_CREATED,
                event);

        // =========================
        // RESPONSE
        // =========================

        BookingResponseDTO response =
                new BookingResponseDTO();

        BeanUtils.copyProperties(
                saved,
                response);

        return response;
    }

    @Override
    public List<BookingResponseDTO>
    getAllBookings() {

        return bookingRepo.findAll()
                .stream()
                .map(entity -> {

                    BookingResponseDTO dto =
                            new BookingResponseDTO();

                    BeanUtils.copyProperties(
                            entity,
                            dto);

                    return dto;

                }).toList();
    }

    @Override
    public BookingResponseDTO
    getBookingById(Long id) {

        BookingEntity entity =
                bookingRepo.findById(id)
                .orElseThrow(() ->
                        new BookingNotFoundException(
                                "Booking Not Found"));

        BookingResponseDTO dto =
                new BookingResponseDTO();

        BeanUtils.copyProperties(
                entity,
                dto);

        return dto;
    }

    @Override
    public String cancelBooking(
            Long bookingId) {

        BookingEntity entity =
                bookingRepo.findById(
                        bookingId)
                .orElseThrow(() ->
                        new BookingNotFoundException(
                                "Booking Not Found"));

        entity.setStatus(
                BookingStatus.CANCELLED);

        bookingRepo.save(entity);

        return "Booking Cancelled";
    }

    @Override
    public void updateBookingPrice(
            Long bookingId,
            Double amount) {

        BookingEntity entity =
                bookingRepo.findById(
                        bookingId)
                .orElseThrow(() ->
                        new BookingNotFoundException(
                                "Booking Not Found"));

        entity.setTotalAmount(amount);

        bookingRepo.save(entity);
    }
    
    @Override
    public void assignElectrician(
            Long bookingId,
            Long electricianId) {

        BookingEntity booking =
                bookingRepo.findById(bookingId)
                .orElseThrow(() ->
                        new BookingNotFoundException(
                                "Booking Not Found"));

        booking.setElectricianId(
                electricianId);

        booking.setStatus(
                BookingStatus.ASSIGNED);

        bookingRepo.save(booking);
    }
}