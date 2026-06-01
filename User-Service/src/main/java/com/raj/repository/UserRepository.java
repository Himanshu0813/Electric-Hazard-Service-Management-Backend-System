package com.raj.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.raj.entity.UserEntity;
import com.raj.enums.ElectricianAvailability;
import com.raj.enums.Role;

import org.springframework.data.repository.query.Param;
import jakarta.transaction.Transactional;

public interface UserRepository
        extends JpaRepository<UserEntity, Long> {

    Optional<UserEntity> findByMobile(String mobile);

    List<UserEntity>  findByRoleAndAvailability(Role role, ElectricianAvailability availability);
    
 // =========================================
    // ATOMIC LOCK QUERY
    // =========================================

    @Modifying
    @Transactional
    @Query("""
        UPDATE UserEntity u SET u.availability = :busyStatus WHERE u.id = :id AND u.availability = :availableStatus """)
    public int lockElectrician(@Param("id") Long electricianId, @Param("availableStatus") ElectricianAvailability availableStatus, @Param("busyStatus") ElectricianAvailability busyStatus);
    
}