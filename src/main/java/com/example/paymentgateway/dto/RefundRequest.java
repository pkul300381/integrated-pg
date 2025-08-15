package com.example.paymentgateway.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class RefundRequest {
    @NotNull
    private Long paymentId;

    @NotNull
    @Positive
    private Double amount;
}
