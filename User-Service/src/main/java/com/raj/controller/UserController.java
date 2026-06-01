package com.raj.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.LoginRequestDTO;
import com.raj.dto.UserRequestDTO;
import com.raj.dto.UserResponseDTO;
import com.raj.enums.ElectricianAvailability;
import com.raj.service.IUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @PostMapping("/register")
    public ResponseEntity<String>
    register(
            @RequestBody UserRequestDTO dto) {

        return new ResponseEntity<>(

                userService.register(dto),

                HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponseDTO>
    login(
           
            @RequestBody LoginRequestDTO dto) {

        return ResponseEntity.ok(

                userService.login(
                        dto.getMobile()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO>
    getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.getUserById(id));
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<UserResponseDTO>>
    getAvailableElectricians() {

        return ResponseEntity.ok(

                userService
                .getAvailableElectricians());
    }
    
 // =========================================
 // LOCK ELECTRICIAN
 // =========================================

 @PostMapping("/{id}/lock")
 public ResponseEntity<Boolean>
 lockElectrician(
         @PathVariable Long id) {

     return ResponseEntity.ok(
             userService.lockElectrician(id));
 }

 // =========================================
 // UPDATE AVAILABILITY
 // =========================================

    @PutMapping("/{id}/availability/{status}")
    public ResponseEntity<String>
    updateAvailability(

            @PathVariable Long id,

            @PathVariable
            ElectricianAvailability status) {

        return ResponseEntity.ok(

                userService
                .updateAvailability(
                        id,
                        status));
    }

    @GetMapping("/mobile/{mobile}")
    public ResponseEntity<UserResponseDTO>
    getUserByMobile(
            @PathVariable String mobile) {

        return ResponseEntity.ok(
                userService.getUserByMobile(mobile));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>>
    getAllUsers() {

        return ResponseEntity.ok(
                userService.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String>
    updateUser(

            @PathVariable Long id,

            @RequestBody UserRequestDTO dto) {

        return ResponseEntity.ok(

                userService.updateUser(
                        id,
                        dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String>
    deleteUser(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                userService.deleteUser(id));
    }
}