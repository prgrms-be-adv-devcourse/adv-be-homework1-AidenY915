package com.example.homework.purchase.presentation.dto;

import com.example.homework.purchase.application.dto.OrderCommand;
import com.example.homework.purchase.domain.PurchaseOrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderRequest(
        UUID id,
        UUID productId, UUID sellerId, UUID memberId, BigDecimal amount, PurchaseOrderStatus status,
        LocalDateTime createdAt, LocalDateTime updatedAt
) {
    public OrderCommand toCommand(){
        return new OrderCommand(id,
                productId, sellerId, memberId, amount, status,
                createdAt, updatedAt);
    }

}

