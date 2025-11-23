package com.example.homework.payment.presentation.dto;

import com.example.homework.payment.application.dto.PaymentCommand;

import java.util.UUID;

public record PaymentRequest(
        UUID paymentKey,
        UUID orderId,
        int amount
) {
    public PaymentCommand toCommand(){
        return new PaymentCommand(paymentKey, orderId, amount);
    }
}
