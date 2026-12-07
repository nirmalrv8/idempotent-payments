package com.payments.idempotent_payments;

import lombok.Data;

@Data 
public class PaymentRequest {
  private String idempotencyKey;
  private Double amount;
  private String currency;
  private String details;
}
