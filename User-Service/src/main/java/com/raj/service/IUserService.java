package com.raj.service;

import java.util.List;

import com.raj.dto.UserRequestDTO;
import com.raj.dto.UserResponseDTO;
import com.raj.enums.ElectricianAvailability;

public interface IUserService {

    String register(UserRequestDTO dto);

    UserResponseDTO login(String mobile);

    UserResponseDTO getUserById(Long id);

    UserResponseDTO getUserByMobile(String mobile);

    List<UserResponseDTO> getAllUsers();

    String updateUser(
            Long id,
            UserRequestDTO dto);

    String deleteUser(Long id);

    List<UserResponseDTO>
    getAvailableElectricians();

    String updateAvailability(
            Long electricianId,
            ElectricianAvailability availability);
    
    boolean lockElectrician(Long electricianId);
    
    
}