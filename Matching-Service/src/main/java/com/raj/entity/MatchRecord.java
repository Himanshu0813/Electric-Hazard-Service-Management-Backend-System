package com.raj.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "MATCH_RECORD")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatchRecord {
	
	@Id
	@SequenceGenerator(sequenceName = "match_seq_gen", name = "MATCH_SEQ")
     @GeneratedValue(generator = "match_seq_gen", strategy = GenerationType.SEQUENCE)
	  private Long id;
	
	private Long bookingId;
	
	private Long electricianId;

    private Double distance;
    
}
