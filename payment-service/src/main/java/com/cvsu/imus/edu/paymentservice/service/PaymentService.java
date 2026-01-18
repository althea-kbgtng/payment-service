package com.cvsu.imus.edu.paymentservice.service;

import com.cvsu.imus.edu.paymentservice.model.Payment;
import com.cvsu.imus.edu.paymentservice.model.PaymentMethod;
import com.cvsu.imus.edu.paymentservice.model.PaymentStatus;
import com.cvsu.imus.edu.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PaymentService {

    private final PaymentRepository repo;

    public PaymentService(PaymentRepository repo) {
        this.repo = repo;
    }

    // CREATE PAYMENT
    public Payment createPayment(Payment payment) {

        // ❌ Prevent double payment for same order
        if (!repo.findByOrderId(payment.getOrderId()).isEmpty()) {
            throw new RuntimeException("Order already has a payment");
        }

        // 💡 Auto-process CASH payments
        if (payment.getMethod() == PaymentMethod.CASH) {
            payment.setStatus(PaymentStatus.PAID);
            payment.setPaidAt(LocalDateTime.now());
        } else {
            payment.setStatus(PaymentStatus.PENDING);
        }

        return repo.save(payment);
    }

    // GET TOTAL PAID (used by controller)
    public double getTotalPaidByOrder(Long orderId) {
        return repo.findByOrderId(orderId)
                .stream()
                .filter(p -> p.getStatus() == PaymentStatus.PAID)
                .mapToDouble(Payment::getAmount)
                .sum();
    }
}
