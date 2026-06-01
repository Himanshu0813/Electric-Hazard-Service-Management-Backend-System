package com.raj.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.raj.dto.UserRequestDTO;
import com.raj.dto.UserResponseDTO;
import com.raj.entity.UserEntity;
import com.raj.enums.ElectricianAvailability;
import com.raj.enums.Role;
import com.raj.exception.InvalidUserCredentialsException;
import com.raj.exception.UserNotFoundException;
import com.raj.kafka.events.UserEvent;
import com.raj.kafka.producer.UserEventProducer;
import com.raj.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserMgmtServiceImpl
        implements IUserService {

    private final UserRepository userRepo;

    private final UserEventProducer producer;

    @Override
    public String register(
            UserRequestDTO dto) {

        if(userRepo.findByMobile(
                dto.getMobile()).isPresent()) {

            throw new RuntimeException(
                    "Mobile already exists");
        }

        UserEntity entity =
                new UserEntity();

        BeanUtils.copyProperties(
                dto,
                entity);

        if(dto.getRole()
                == Role.ELECTRICIAN) {

            entity.setAvailability(
                    ElectricianAvailability.AVAILABLE);

        } else {

            entity.setAvailability(
                    ElectricianAvailability.OFFLINE);
        }

        UserEntity saved =
                userRepo.save(entity);

        producer.sendUserEvent(

                new UserEvent(
                        "USER_CREATED",
                        saved.getId(),
                        saved.getName(),
                        saved.getRole().name()));

        return "User registered successfully";
    }

    @Override
    public UserResponseDTO login(
            String mobile) {

        UserEntity entity =
                userRepo.findByMobile(mobile)

                .orElseThrow(() ->
                        new InvalidUserCredentialsException(
                                "Invalid mobile"));

        return map(entity);
    }

    @Override
    public UserResponseDTO getUserById(
            Long id) {

        return map(

                userRepo.findById(id)

                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found")));
    }

    @Override
    public UserResponseDTO
    getUserByMobile(String mobile) {

        return map(

                userRepo.findByMobile(mobile)

                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found")));
    }

    @Override
    public List<UserResponseDTO>
    getAllUsers() {

        return userRepo.findAll()

                .stream()

                .map(this::map)

                .toList();
    }

    @Override
    public String updateUser(
            Long id,
            UserRequestDTO dto) {

        UserEntity entity =
                userRepo.findById(id)

                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found"));

        BeanUtils.copyProperties(
                dto,
                entity);

        userRepo.save(entity);

        producer.sendUserEvent(

                new UserEvent(
                        "USER_UPDATED",
                        entity.getId(),
                        entity.getName(),
                        entity.getRole().name()));

        return "User updated successfully";
    }

    @Override
    public String deleteUser(Long id) {

        UserEntity entity =
                userRepo.findById(id)

                .orElseThrow(() ->
                        new UserNotFoundException(
                                "User not found"));

        userRepo.delete(entity);

        producer.sendUserEvent(

                new UserEvent(
                        "USER_DELETED",
                        entity.getId(),
                        entity.getName(),
                        entity.getRole().name()));

        return "User deleted successfully";
    }

    @Override
    public List<UserResponseDTO>
    getAvailableElectricians() {

        return userRepo

                .findByRoleAndAvailability(
                        Role.ELECTRICIAN,
                        ElectricianAvailability.AVAILABLE)

                .stream()

                .map(this::map)

                .toList();
    }

    @Override
    public String updateAvailability(
            Long electricianId,
            ElectricianAvailability availability) {

        UserEntity entity =
                userRepo.findById(
                        electricianId)

                .orElseThrow(() ->
                        new UserNotFoundException(
                                "Electrician not found"));

        entity.setAvailability(
                availability);

        userRepo.save(entity);

        producer.sendUserEvent(

                new UserEvent(
                        "AVAILABILITY_CHANGED",
                        entity.getId(),
                        entity.getName(),
                        entity.getRole().name()));

        return "Availability updated";
    }

    private UserResponseDTO
    map(UserEntity entity) {

        UserResponseDTO dto =
                new UserResponseDTO();

        BeanUtils.copyProperties(
                entity,
                dto);

        return dto;
    }
    
    @Override
    public boolean lockElectrician(
            Long electricianId) {

        int updatedRows =
                userRepo.lockElectrician(

                        electricianId,

                        ElectricianAvailability.AVAILABLE,

                        ElectricianAvailability.BUSY);

        return updatedRows > 0;
    }
}