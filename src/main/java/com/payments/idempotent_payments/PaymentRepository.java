package com.payments.idempotent_payments;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
  Payment findByIdempotencyKey(String idempotencyKey);
  
}
