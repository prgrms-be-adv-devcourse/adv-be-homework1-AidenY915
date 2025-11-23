package com.example.homework.payment.application;

import com.example.homework.common.ResponseEntity;
import com.example.homework.payment.application.dto.PaymentCommand;
import com.example.homework.payment.application.dto.PaymentInfo;
import com.example.homework.payment.client.TossPaymentClient;
import com.example.homework.payment.client.dto.TossPaymentResponse;
import com.example.homework.payment.domain.Payment;
import com.example.homework.payment.domain.PaymentRepository;
import com.example.homework.purchase.application.OrderService;
import com.example.homework.purchase.domain.PurchaseOrder;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final TossPaymentClient tossPaymentClient;
    private final OrderService orderService;

    public ResponseEntity<List<PaymentInfo>> findAll(Pageable pageable) {
        Page<Payment> page = paymentRepository.findAll(pageable);
        List<PaymentInfo> payments = page.stream()
                .map(PaymentInfo::from)
                .toList();
        return new ResponseEntity<>(HttpStatus.OK.value(), payments, page.getTotalElements());
    }

    public ResponseEntity<PaymentInfo> confirm(PaymentCommand command) {
        TossPaymentResponse tossPayment = tossPaymentClient.confirm(command);
        UUID orderId = UUID.fromString(tossPayment.orderId());
        PurchaseOrder order = orderService.findEntity(orderId);
        Payment payment = Payment.create(
                tossPayment.paymentKey(),
                tossPayment.orderId(),
                tossPayment.totalAmount()
        );
        LocalDateTime approvedAt = tossPayment.approvedAt() != null ? tossPayment.approvedAt().toLocalDateTime() : null;
        LocalDateTime requestedAt = tossPayment.requestedAt() != null ? tossPayment.requestedAt().toLocalDateTime() : null;
        payment.markConfirmed(tossPayment.method(), approvedAt, requestedAt);

        Payment saved = paymentRepository.save(payment);
        orderService.markPaid(order);
        return new ResponseEntity<>(HttpStatus.CREATED.value(), PaymentInfo.from(saved), 1L);
    }
}