package com.aditya.gateway;

import com.aditya.bankingSystem.PaytmBankingSystem;
import com.aditya.payment.PaymentRequest;

public class PaytmGateway extends PaymentGateway {
  public PaytmGateway(PaymentRequest paymentRequest) {
    super(paymentRequest, new PaytmBankingSystem());
  }

  protected boolean validatePayment(PaymentRequest request) {
    // Paytm-specific validation logic
    System.out.println(
        "Validating payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Paytm.");
    return request.getAmount() > 0 && request.getCurrency().equals("INR");
  }

  protected boolean initiatePayment(PaymentRequest request) {
    // Paytm-specific initiation logic
    System.out.println(
        "Initiating payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Paytm.");
    try {
      return bankingSystem.processPayment(request.getAmount());
    } catch (Exception e) {
      System.out.println("Error during payment initiation: " + e.getMessage());
      return false;
    }
  }

  protected boolean confirmPayment(PaymentRequest request) {
    // Paytm-specific confirmation logic
    System.out.println(
        "Confirming payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Paytm.");
    return true; // Assuming confirmation is always successful for simplicity
  }
}
