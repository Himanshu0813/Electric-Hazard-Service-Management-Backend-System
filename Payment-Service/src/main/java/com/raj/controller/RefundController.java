package com.raj.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.raj.dto.request.RefundRequestDTO;
import com.raj.dto.response.RefundResponseDTO;
import com.raj.service.IRefundService;

@RestController
@RequestMapping("/refund")
public class RefundController {

    @Autowired
    private IRefundService refundService;

    @PostMapping
    public RefundResponseDTO refund(
            @RequestBody RefundRequestDTO request) {

        return refundService
                .refundPayment(request);
    }
}