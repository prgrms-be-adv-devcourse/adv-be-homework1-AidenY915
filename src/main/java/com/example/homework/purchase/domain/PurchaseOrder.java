package com.example.homework.purchase.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter //DDD 패턴을 위해 Setter 제거 및 생성자 private
@NoArgsConstructor //JPA reflection을 위해 필수
@Entity
@Table(name = "\"purchase_order\"", schema = "public")
public class PurchaseOrder {
    private PurchaseOrder(UUID productId, UUID sellerId, UUID memberId, BigDecimal amount) {
        this.productId = productId;
        this.sellerId = sellerId;
        this.memberId = memberId;
        this.amount = amount;
    }

    @Id
    private UUID id;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Column(name = "seller_id", nullable = false)
    private UUID sellerId;

    @Column(name = "member_id", nullable = false)
    private UUID memberId;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PurchaseOrderStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public static PurchaseOrder create(UUID productId, UUID sellerId, UUID memberId, BigDecimal amount){
        PurchaseOrder purchaseOrder = new PurchaseOrder(productId, sellerId, memberId, amount);
//        purchaseOrder.id = UUID.randomUUID();
//        purchaseOrder.status = PurchaseOrderStatus.CREATED;
//        purchaseOrder.createdAt = LocalDateTime.now();
        return purchaseOrder;
    }

    public void markPaid() {
        this.status = PurchaseOrderStatus.PAID;
    }

    public void cancel() {
        this.status = PurchaseOrderStatus.CANCELED;
    }

    @PrePersist
    public void onCreate() {
        LocalDateTime now = LocalDateTime.now();
        if (id == null) {
            id = UUID.randomUUID();
        }
        createdAt = now;
        updatedAt = now;
        if (status == null) {
            status = PurchaseOrderStatus.CREATED;
        }
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void changeStatus(PurchaseOrderStatus status) {
        this.status = status;
    }
}
