package com.example.homework.purchase.application.dto;

import com.example.homework.purchase.domain.PurchaseOrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderCommand(UUID id,
                           UUID productId, UUID sellerId, UUID memberId, BigDecimal amount, PurchaseOrderStatus status,
                           LocalDateTime createdAt, LocalDateTime updatedAt
) {
}
