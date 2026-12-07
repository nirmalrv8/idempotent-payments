package com.payments.idempotent_payments;

import org.springframework.stereotype.Service;

@Service 
public class PaymentService {

  private final PaymentRepository paymentRepository;

  public PaymentService(PaymentRepository paymentRepository) {
    this.paymentRepository = paymentRepository;
  }

  public void handlePaymentGateway() {
    System.out.println("Calling payment gateway API to process the payment...");
    // update the local payment status based on the response from the payment gateway
    // for now just keep it as PENDING, in real scenario we will update it based on the response from the payment gateway
    // payment.setStatus(paymentGatewayResponse.getStatus());
    // this.paymentRepository.save(payment);
  }

  public Payment handleExistingPayment(Payment existingPayment) {
    System.out.println("Existing payment found with idempotency key: " + existingPayment.getIdempotencyKey());
    System.out.println("Payment details: " + existingPayment.toString());
    if (
      existingPayment.getStatus() == PaymentStatus.PENDING ||
      existingPayment.getStatus() == PaymentStatus.FAILED
    ) {
      this.handlePaymentGateway();
      existingPayment.setStatus(PaymentStatus.SUCCESS); // just for testing, in real scenario we will update it based on the response from the payment gateway
      this.paymentRepository.save(existingPayment);
      return existingPayment;
    } else if (existingPayment.getStatus() == PaymentStatus.SUCCESS) {
      return existingPayment;
    }
    return null;
  }

  public Payment newPayment(PaymentRequest paymentRequest) {
    Payment payment = new Payment();
    payment.setIdempotencyKey(paymentRequest.getIdempotencyKey());
    payment.setAmount(paymentRequest.getAmount());
    payment.setCurrency(paymentRequest.getCurrency());
    payment.setStatus(PaymentStatus.PENDING);
    payment.setDetails(paymentRequest.getDetails());
    this.paymentRepository.save(payment);

    // call payment gateway API to process the payment
    this.handlePaymentGateway();

    // return the payment object
    return payment;
  }

  public Payment processPayment(PaymentRequest paymentRequest) {
    // check already existing payment with the same idempotency key
    String idempotencyKey = paymentRequest.getIdempotencyKey();
    Payment existingPayment = this.paymentRepository.findByIdempotencyKey(idempotencyKey);

    // if exists, return the existing payment
    if (existingPayment != null) {
       return this.handleExistingPayment(existingPayment);
    } else {
      return this.newPayment(paymentRequest);
    }
  }
  
}
