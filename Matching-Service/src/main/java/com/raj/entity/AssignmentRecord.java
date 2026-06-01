package com.raj.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.raj.enums.AssignmentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "ASSIGN_MATCH_RECORD")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignmentRecord {

    @Id
    @SequenceGenerator(sequenceName = "assign_seq_gen", name = "ASSIGN_SEQ")
    @GeneratedValue(generator = "assign_seq_gen",strategy = GenerationType.SEQUENCE)
    private Long id;

    private Long bookingId;

    private Long electricianId;

    @Enumerated(EnumType.STRING)
    private AssignmentStatus status;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
}

