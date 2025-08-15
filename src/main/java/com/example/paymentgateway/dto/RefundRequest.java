package com.example.paymentgateway.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class RefundRequest {
    @NotNull
    private Long paymentId;

    @NotNull
    @Positive
    private BigDecimal amount;
    private Double amount;

}
