package com.example.paymentgateway.repository;

import com.example.paymentgateway.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
