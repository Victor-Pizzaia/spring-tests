package com.victor.test.service.impl;

import com.victor.test.mapper.PaymentMapper;
import com.victor.test.model.PaymentRequest;
import com.victor.test.model.PaymentResponse;
import com.victor.test.model.PaymentStatus;
import com.victor.test.model.entity.Payment;
import com.victor.test.repository.PaymentRepository;
import com.victor.test.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;

    @Override
    public PaymentResponse authorizePayment(final PaymentRequest paymentRequest) {
        Payment paymentSaved = paymentRepository.save(paymentMapper.paymentRequestToPayment(paymentRequest));
        return paymentMapper.paymentToPaymentResponse(paymentSaved);
    }

    @Override
    @Transactional
    public void capturePayment(final UUID id) {
        paymentRepository.updateStatus(id, PaymentStatus.CAPTURED, Date.from(Instant.now()));
    }
}
