package com.raj.dto;

import java.io.Serializable;

import com.raj.enums.Role;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class UserRequestDTO implements Serializable{
	
	
	@NonNull
	private String name;
	@NonNull
	private String mobile;
	@NonNull
	private Role role;
	
	private String gender;
	@NonNull
	private String place;
	@NonNull
	private String country;
	
	

	

}
