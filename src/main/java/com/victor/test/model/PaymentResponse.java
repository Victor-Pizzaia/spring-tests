package com.victor.test.model;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentResponse(UUID id, BigDecimal amount, String payer, String payee, PaymentStatus status) {
}
