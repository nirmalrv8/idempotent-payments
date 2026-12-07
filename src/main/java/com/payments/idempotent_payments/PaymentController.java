package com.payments.idempotent_payments;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;


@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

  @PostMapping
  public String createPayment() {
      System.out.println("Received entity: "  + "Payment created successfully");
      return "Payment created successfully";
  }
  
}
