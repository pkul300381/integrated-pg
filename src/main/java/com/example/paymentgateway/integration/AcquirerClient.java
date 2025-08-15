package com.example.paymentgateway.integration;

import org.springframework.stereotype.Component;

@Component
public class AcquirerClient {

    public void processPayment(String orderId, Double amount) {
        // TODO: integrate with external acquirer
    }

    public void processRefund(Long paymentId, Double amount) {
        // TODO: integrate with external acquirer for refunds
    }
}
