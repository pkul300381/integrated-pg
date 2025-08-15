package com.example.paymentgateway.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {
    private Long id;
    private String status;
    private Double amount;
    private String currency;
}
