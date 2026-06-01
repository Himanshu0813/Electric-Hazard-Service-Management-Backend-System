package com.raj.service;

import com.raj.dto.request.RefundRequestDTO;
import com.raj.dto.response.RefundResponseDTO;

public interface IRefundService {

   public  RefundResponseDTO refundPayment(RefundRequestDTO request);

}