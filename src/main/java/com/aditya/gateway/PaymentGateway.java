package com.aditya.gateway;

import com.aditya.bankingSystem.BankingSystem;
import com.aditya.payment.PaymentRequest;

public abstract class PaymentGateway implements IPaymentGateway {
  BankingSystem bankingSystem;
  PaymentRequest paymentRequest;

  public PaymentGateway(PaymentRequest paymentRequest, BankingSystem bankingSystem) {
    this.paymentRequest = paymentRequest;
    this.bankingSystem = bankingSystem;
  }

  // Template method defining the steps for processing a payment
  @Override
  public boolean processPayment() {
    if (!validatePayment(paymentRequest)) {
      System.out.println("Payment validation failed.");
      return false;
    }
    if (!initiatePayment(paymentRequest)) {
      System.out.println("Payment initiation failed.");
      return false;
    }
    if (!confirmPayment(paymentRequest)) {
      System.out.println("Payment confirmation failed.");
      return false;
    }
    return true;
  }

  // Steps to be implemented by subclasses
  protected abstract boolean validatePayment(PaymentRequest request);

  protected abstract boolean initiatePayment(PaymentRequest request);

  protected abstract boolean confirmPayment(PaymentRequest request);
}
