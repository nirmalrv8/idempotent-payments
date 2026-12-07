package com.payments.idempotent_payments;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data 
public class PaymentRequest {
  @NotBlank(message = "Idempotency key is required")
  private String idempotencyKey;

  @NotNull(message = "Amount is required")
  @Positive(message = "Amount must be greater than zero")
  private Double amount;

  @NotBlank(message = "Currency is required")
  @Pattern(regexp = "[A-Z]{3}", message = "Currency must be a 3-letter uppercase code")
  private String currency;

  private String details;
}
