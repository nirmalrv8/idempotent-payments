package com.payments.idempotent_payments;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name = "payments")
public class Payment {
  
  @Id 
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column 
  private String idempotencyKey;

  @Column 
  private Double amount;

  @Column 
  private String currency;

  @Enumerated(EnumType.STRING)
  @Column
  private PaymentStatus status;

  @Column 
  private String details;

}
