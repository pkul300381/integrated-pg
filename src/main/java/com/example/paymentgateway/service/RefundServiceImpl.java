package com.example.paymentgateway.service;

import com.example.paymentgateway.dto.RefundRequest;
import com.example.paymentgateway.dto.RefundResponse;
import com.example.paymentgateway.model.Refund;
import com.example.paymentgateway.repository.RefundRepository;
import com.example.paymentgateway.integration.AcquirerClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RefundServiceImpl implements RefundService {

    private final RefundRepository refundRepository;
    private final AcquirerClient acquirerClient;

    @Override
    public RefundResponse createRefund(RefundRequest request) {
        // TODO: implement refund logic and integrate with acquirer
        log.info("Creating refund for payment {}", request.getPaymentId());
        Refund refund = new Refund();
        refund.setPaymentId(request.getPaymentId());
        refund.setAmount(request.getAmount());
        refund.setStatus("PENDING");
        refund = refundRepository.save(refund);
        return RefundResponse.builder()
                .id(refund.getId())
                .status(refund.getStatus())
                .amount(refund.getAmount())
                .build();
    }

    @Override
    public RefundResponse getRefund(Long id) {
        // TODO: implement retrieval logic
        return refundRepository.findById(id)
                .map(r -> RefundResponse.builder()
                        .id(r.getId())
                        .status(r.getStatus())
                        .amount(r.getAmount())
                        .build())
                .orElse(null);
    }
}
