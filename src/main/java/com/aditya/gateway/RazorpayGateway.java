package com.aditya.gateway;

import com.aditya.bankingSystem.RazorpayBankingSystem;
import com.aditya.payment.PaymentRequest;

public class RazorpayGateway extends PaymentGateway {

  public RazorpayGateway(PaymentRequest paymentRequest) {
    super(paymentRequest, new RazorpayBankingSystem());
  }

  protected boolean validatePayment(PaymentRequest request) {
    // Razorpay-specific validation logic
    System.out.println(
        "Validating payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Razorpay.");
    return request.getAmount() > 0
        && (request.getCurrency().equals("INR") || request.getCurrency().equals("USD"));
  }

  protected boolean initiatePayment(PaymentRequest request) {
    // Razorpay-specific initiation logic
    System.out.println(
        "Initiating payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Razorpay.");
    try {
      return bankingSystem.processPayment(request.getAmount());
    } catch (Exception e) {
      System.out.println("Error during payment initiation: " + e.getMessage());
      return false;
    }
  }

  protected boolean confirmPayment(PaymentRequest request) {
    // Razorpay-specific confirmation logic
    System.out.println(
        "Confirming payment for "
            + request.getAmount()
            + " "
            + request.getCurrency()
            + " through Razorpay.");
    return true; // Assuming confirmation is always successful for simplicity
  }
}
