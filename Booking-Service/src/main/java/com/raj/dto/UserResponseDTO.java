package com.raj.dto;

import java.io.Serializable;

import javax.management.relation.Role;

import com.raj.enums.ElectricianAvailability;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
@Data
public class UserResponseDTO implements Serializable{

	private Long id;
	
	@NonNull
	private String name;
	@NonNull
	private String mobile;
	@NonNull
	private Role role;
	@NonNull
	private String gender;
	@NonNull
	private String place;
	@NonNull
	private String country;

    @NonNull
	private ElectricianAvailability availability;

	
}
