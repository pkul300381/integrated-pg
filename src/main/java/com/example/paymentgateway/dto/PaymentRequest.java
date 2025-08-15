package com.example.paymentgateway.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class PaymentRequest {
    @NotNull
    private String orderId;

    @NotNull
    @Positive
    private BigDecimal amount;
    private Double amount;

    @NotNull
    private String currency;
}
