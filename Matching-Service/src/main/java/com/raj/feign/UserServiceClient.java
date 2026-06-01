package com.raj.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "USER-SERVICE")
public interface UserServiceClient {
	
	  @PostMapping("/users/{id}/lock")
	    boolean lockElectrician(
	            @PathVariable("id")
	            Long electricianId);

    @PutMapping(
            "/users/{id}/availability/{status}")
    String updateAvailability(

            @PathVariable("id")
            Long electricianId,

            @PathVariable("status")
            String status);
}