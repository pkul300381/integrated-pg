package com.example.paymentgateway.service;

import com.example.paymentgateway.dto.PaymentRequest;
import com.example.paymentgateway.dto.PaymentResponse;
import com.example.paymentgateway.model.Payment;
import com.example.paymentgateway.repository.PaymentRepository;
import com.example.paymentgateway.integration.AcquirerClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final AcquirerClient acquirerClient;

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {
        // TODO: implement payment creation logic and integrate with acquirer
        log.info("Creating payment for order {}", request.getOrderId());
        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setAmount(request.getAmount());
        payment.setCurrency(request.getCurrency());
        payment.setStatus("PENDING");
        payment = paymentRepository.save(payment);
        return PaymentResponse.builder()
                .id(payment.getId())
                .status(payment.getStatus())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .build();
    }

    @Override
    public PaymentResponse getPayment(Long id) {
        // TODO: implement retrieval logic and possibly caching
        return paymentRepository.findById(id)
                .map(p -> PaymentResponse.builder()
                        .id(p.getId())
                        .status(p.getStatus())
                        .amount(p.getAmount())
                        .currency(p.getCurrency())
                        .build())
                .orElse(null);
    }
}
