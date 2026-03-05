package com.victor.test.service;

import com.victor.test.model.PaymentRequest;
import com.victor.test.model.PaymentResponse;

import java.util.UUID;

public interface PaymentService {

    PaymentResponse authorizePayment(final PaymentRequest paymentRequest);
    void capturePayment(final UUID id);
}
