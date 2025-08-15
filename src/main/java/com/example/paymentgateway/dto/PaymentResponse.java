package com.example.paymentgateway.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PaymentResponse {
    private Long id;
    private String status;
    private BigDecimal amount;
    private Double amount;
    private String currency;
}
