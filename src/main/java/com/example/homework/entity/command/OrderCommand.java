package com.example.homework.entity.command;

import com.example.homework.entity.dto.purchaseOrder.PurchaseOrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderCommand(UUID id,
                           UUID productId, UUID sellerId, UUID memberId, BigDecimal amount, PurchaseOrderStatus status,
                           LocalDateTime createdAt, LocalDateTime updatedAt
) {
}
