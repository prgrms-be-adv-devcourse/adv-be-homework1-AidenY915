package com.example.homework.repository;


import com.example.homework.entity.dto.purchaseOrder.PurchaseOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class OrderRepository {
    private final OrderJpaRepository orderJpaRepository;

    public Page<PurchaseOrder> findAll(Pageable pageable){
        return orderJpaRepository.findAll(pageable);
    }

    public Optional<PurchaseOrder> findById(UUID id) {
        return orderJpaRepository.findById(id);
    }

    public PurchaseOrder save(PurchaseOrder purchaseOrder){
        return orderJpaRepository.save(purchaseOrder);
    }



}
