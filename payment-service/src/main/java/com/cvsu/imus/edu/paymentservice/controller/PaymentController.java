package com.cvsu.imus.edu.paymentservice.controller;

import com.cvsu.imus.edu.paymentservice.model.Payment;
import com.cvsu.imus.edu.paymentservice.service.PaymentService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    // CREATE PAYMENT
    @PostMapping
    public Payment create(@RequestBody Payment payment) {
        return service.createPayment(payment);
    }

    // 💡 OUTSIDE-THE-BOX FEATURE
    // Get total PAID amount per order
    @GetMapping("/order/{orderId}/summary")
    public double getTotalPaid(@PathVariable Long orderId) {
        return service.getTotalPaidByOrder(orderId);
    }
}
