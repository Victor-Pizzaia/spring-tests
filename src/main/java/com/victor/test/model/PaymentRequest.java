package com.victor.test.model;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.math.BigDecimal;

public record PaymentRequest(@NotNull BigDecimal amount, @NotNull @CPF String payer, @NotNull @CPF String payee) {
}
