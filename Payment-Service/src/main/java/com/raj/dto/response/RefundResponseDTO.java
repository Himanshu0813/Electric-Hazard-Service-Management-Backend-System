package com.raj.dto.response;

import com.raj.payment.enums.RefundStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundResponseDTO {

    private Long refundId;

    private Long paymentId;

    private Double refundAmount;

    private String refundTransactionId;

    private RefundStatus status;

    private String message;

}