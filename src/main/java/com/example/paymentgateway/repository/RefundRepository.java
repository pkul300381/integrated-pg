package com.example.paymentgateway.repository;

import com.example.paymentgateway.model.Refund;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RefundRepository extends JpaRepository<Refund, Long> {
}
