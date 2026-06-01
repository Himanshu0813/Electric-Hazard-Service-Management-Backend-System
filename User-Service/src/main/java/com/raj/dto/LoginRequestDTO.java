package com.raj.dto;

import lombok.Data;
import lombok.NonNull;

@Data
public class LoginRequestDTO {

   @NonNull
    private String mobile;
    
}