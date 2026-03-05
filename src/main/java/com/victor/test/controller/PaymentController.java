package com.victor.test.controller;

import com.victor.test.model.PaymentRequest;
import com.victor.test.model.PaymentResponse;
import com.victor.test.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/authorize")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<@NonNull PaymentResponse> authorizePayment(@RequestBody @Valid final PaymentRequest paymentRequest) {
        return ResponseEntity.ok(paymentService.authorizePayment(paymentRequest));
    }

    @PatchMapping("{id}")
    public ResponseEntity<@NonNull Void> capturePayment(@PathVariable @Valid final UUID id) {
        paymentService.capturePayment(id);
        return ResponseEntity.ok().build();
    }
}
