package com.example.paymentgateway.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RefundResponse {
    private Long id;
    private String status;
    private Double amount;
}
