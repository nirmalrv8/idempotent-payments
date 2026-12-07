package com.payments.idempotent_payments;

import org.springframework.stereotype.Service;

@Service 
public class PaymentService {

  private final PaymentRepository paymentRepository;

  public PaymentService(PaymentRepository paymentRepository) {
    this.paymentRepository = paymentRepository;
  }

  public Payment processPayment(PaymentRequest paymentRequest) {
    // check already existing payment with the same idempotency key
    String idempotencyKey = paymentRequest.getIdempotencyKey();
    Payment existingPayment = this.paymentRepository.findByIdempotencyKey(idempotencyKey);

    // if exists, return the existing payment
    if (existingPayment != null) {
      return existingPayment;
    }

    // if not, process the payment and save it to the database
    Payment payment = new Payment();
    // ... set payment properties based on paymentRequest
    return this.paymentRepository.save(payment);
  }
  
}
