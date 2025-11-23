package com.example.homework.purchase.application;

import com.example.homework.common.ResponseEntity;
import com.example.homework.purchase.application.dto.OrderCommand;
import com.example.homework.purchase.domain.PurchaseOrder;
import com.example.homework.purchase.domain.PurchaseOrderStatus;
import com.example.homework.purchase.application.dto.OrderInfo;
import com.example.homework.purchase.domain.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    public ResponseEntity<OrderInfo> create(OrderCommand command) {
        PurchaseOrder order = PurchaseOrder.create(command.productId(), command.sellerId(), command.memberId(), command.amount());
        PurchaseOrder rslt = orderRepository.save(order);
        OrderInfo info = OrderInfo.from(rslt);

        return new ResponseEntity<>(HttpStatus.OK.value(), info, 1L);
    }

    public ResponseEntity<List<OrderInfo>> findAll(Pageable pageable) {
        Page<PurchaseOrder> page = orderRepository.findAll(pageable);
        List<OrderInfo> list = page.getContent()
                .stream()
                .map(OrderInfo::from)
                .toList();

        return new ResponseEntity<>(HttpStatus.OK.value(), list, page.getTotalElements());
    }

    public ResponseEntity<OrderInfo> statusChange(UUID id, PurchaseOrderStatus status) {
        PurchaseOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        order.changeStatus(status);
        PurchaseOrder saved = orderRepository.save(order);
        OrderInfo info = OrderInfo.from(saved);

        return new ResponseEntity<>(HttpStatus.OK.value(), info, 1L);
    }

    public ResponseEntity<OrderInfo> cancelPayment(UUID id) {
        PurchaseOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));

        order.cancel();
        PurchaseOrder saved = orderRepository.save(order);
        OrderInfo info = OrderInfo.from(saved);

        return new ResponseEntity<>(HttpStatus.OK.value(), info, 1L);
    }

    public PurchaseOrder findEntity(UUID id) {
        return orderRepository.findById(id).orElseThrow();
    }

    public void markPaid(PurchaseOrder order) {
        if(order.getId() == null) return;
        order.changeStatus(PurchaseOrderStatus.PAID);
        orderRepository.save(order);
    }
}
