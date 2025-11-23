package com.example.homework.payment.application.dto;

import java.util.UUID;

public record PaymentCommand(
        UUID paymentKey,
        UUID orderId,
        int amount
) {
}
