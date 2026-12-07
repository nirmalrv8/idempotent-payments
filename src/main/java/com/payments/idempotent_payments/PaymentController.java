package com.payments.idempotent_payments;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

  private final PaymentService paymentService;

  public PaymentController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @PostMapping
  public Payment createPayment(@Valid @RequestBody PaymentRequest paymentRequest) {
    Payment payment = this.paymentService.processPayment(paymentRequest);
    System.out.println("Payment processed with idempotency key: " + paymentRequest.getIdempotencyKey());
    System.out.println("Payment details: " + payment.toString());
    return payment;
  }
  
}
