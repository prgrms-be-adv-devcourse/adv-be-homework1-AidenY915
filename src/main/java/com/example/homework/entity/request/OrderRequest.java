package com.example.homework.entity.request;

import com.example.homework.entity.command.OrderCommand;
import com.example.homework.entity.dto.purchaseOrder.PurchaseOrderStatus;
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

