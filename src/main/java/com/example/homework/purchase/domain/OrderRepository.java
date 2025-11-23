package com.example.homework.purchase.domain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.UUID;

public interface OrderRepository {
    public Page<PurchaseOrder> findAll(Pageable pageable);

    public Optional<PurchaseOrder> findById(UUID id);

    public PurchaseOrder save(PurchaseOrder purchaseOrder);

}
