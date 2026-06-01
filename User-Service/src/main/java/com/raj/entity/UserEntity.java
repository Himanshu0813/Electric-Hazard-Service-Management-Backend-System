package com.raj.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.raj.enums.ElectricianAvailability;
import com.raj.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor

@Table(name = "USERS")

@Entity
public class UserEntity
        implements Serializable {

    // =====================================================
    // ID
    // =====================================================

    @Id
    @SequenceGenerator(
            name = "user_seq_gen",
            sequenceName = "USER_SEQ",
            initialValue = 1,
            allocationSize = 1)

    @GeneratedValue(
            generator = "user_seq_gen",
            strategy = GenerationType.SEQUENCE)

    private Long id;

  
    @NonNull
    @Column(length = 30)
    private String name;

    @NonNull
    @Column(length = 15)
    private String mobile;

    @Enumerated(EnumType.STRING)
    private Role role;

    @NonNull
    @Column(length = 20)
    private String gender;

    @NonNull
    @Column(length = 40)
    private String place;

    @NonNull
    @Column(length = 40)
    private String country;

    @Enumerated(EnumType.STRING)
    private ElectricianAvailability availability;


    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdOn;

    @UpdateTimestamp
    private LocalDateTime updatedOn;

}