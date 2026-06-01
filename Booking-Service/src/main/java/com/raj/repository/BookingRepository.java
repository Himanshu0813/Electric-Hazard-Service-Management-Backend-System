package com.raj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.raj.entity.BookingEntity;

public interface BookingRepository
        extends JpaRepository<BookingEntity, Long> {

    List<BookingEntity> findByCustomerId(Long customerId);

    List<BookingEntity> findByElectricianId(Long electricianId);
}