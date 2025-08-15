package com.example.paymentgateway.service;

import com.example.paymentgateway.dto.RefundRequest;
import com.example.paymentgateway.dto.RefundResponse;

public interface RefundService {
    RefundResponse createRefund(RefundRequest request);
    RefundResponse getRefund(Long id);
}
