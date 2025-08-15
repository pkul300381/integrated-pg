package com.example.paymentgateway.controller;

import com.example.paymentgateway.dto.RefundRequest;
import com.example.paymentgateway.dto.RefundResponse;
import com.example.paymentgateway.service.RefundService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/refunds")
@RequiredArgsConstructor
@Slf4j
public class RefundController {

    private final RefundService refundService;

    @PostMapping
    public ResponseEntity<RefundResponse> createRefund(@Valid @RequestBody RefundRequest request) {
        log.info("Received request to refund payment {}", request.getPaymentId());
        RefundResponse response = refundService.createRefund(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RefundResponse> getRefund(@PathVariable Long id) {
        log.info("Fetching refund with id {}", id);
        RefundResponse response = refundService.getRefund(id);
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }
}
