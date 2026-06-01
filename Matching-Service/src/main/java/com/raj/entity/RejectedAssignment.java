package com.raj.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "REJECTED_ASSIGN_RECORD")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RejectedAssignment {
	
	    @Id
	    @SequenceGenerator(sequenceName = "reject_assign_seq_gen", name = "REJECT_ASSIGN_SEQ")
	    @GeneratedValue( generator = "reject_assign_seq_gen", strategy = GenerationType.SEQUENCE)
	    private Long id;

	    private Long bookingId;

	    private Long electricianId;

}
