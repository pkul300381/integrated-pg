package com.example.paymentgateway.integration;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;


@Component
public class AcquirerClient {


    public void processPayment(String orderId, BigDecimal amount) {
        // TODO: integrate with external acquirer
    }

    public void processRefund(Long paymentId, BigDecimal amount) {
        // TODO: integrate with external acquirer
    }
    public void processPayment(String orderId, Double amount) {
        // TODO: integrate with external acquirer
    }

    public void processRefund(Long paymentId, Double amount) {
        // TODO: integrate with external acquirer for refunds
    }
}
