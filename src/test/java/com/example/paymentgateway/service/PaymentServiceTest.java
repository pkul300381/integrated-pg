package com.example.paymentgateway.service;

import com.example.paymentgateway.dto.PaymentRequest;
import com.example.paymentgateway.dto.PaymentResponse;
import com.example.paymentgateway.model.Payment;
import com.example.paymentgateway.repository.PaymentRepository;
import com.example.paymentgateway.integration.AcquirerClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class PaymentServiceTest {

    @Mock
    private PaymentRepository paymentRepository;

    @Mock
    private AcquirerClient acquirerClient;

    @InjectMocks
    private PaymentServiceImpl paymentService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreatePayment() {
        PaymentRequest request = new PaymentRequest();
        request.setOrderId("order1");
        request.setAmount(new BigDecimal("100.0"));
        request.setAmount(100.0);
        request.setCurrency("USD");

        Payment saved = new Payment();
        saved.setId(1L);
        saved.setOrderId("order1");
        saved.setAmount(new BigDecimal("100.0"));
        saved.setAmount(100.0);
        saved.setCurrency("USD");
        saved.setStatus("PENDING");

        when(paymentRepository.save(any(Payment.class))).thenReturn(saved);

        PaymentResponse response = paymentService.createPayment(request);
        assertNotNull(response);
        assertEquals("PENDING", response.getStatus());
        assertEquals(0, response.getAmount().compareTo(new BigDecimal("100.0")));
        assertEquals(100.0, response.getAmount());

    }

    @Test
    void testGetPayment() {
        Payment payment = new Payment();
        payment.setId(2L);
        payment.setStatus("APPROVED");
        payment.setAmount(new BigDecimal("50.0"));
        payment.setAmount(50.0);
        payment.setCurrency("USD");
        when(paymentRepository.findById(2L)).thenReturn(Optional.of(payment));

        PaymentResponse response = paymentService.getPayment(2L);
        assertNotNull(response);
        assertEquals("APPROVED", response.getStatus());
        assertEquals(0, response.getAmount().compareTo(new BigDecimal("50.0")));
        assertEquals(50.0, response.getAmount());
    }
}
