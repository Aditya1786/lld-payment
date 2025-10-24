package com.aditya.gateway;

public class PaymentGatewayProxy implements IPaymentGateway {

  PaymentGateway realPaymentGateway;
  int retries;

  public PaymentGatewayProxy(PaymentGateway paymentGateway, int retries) {
    this.realPaymentGateway = paymentGateway;
    this.retries = retries;
  }

  @Override
  public boolean processPayment() {
    int attempts = 0;
    while (attempts < retries) {
      System.out.println("[PROXY] Attempt " + (attempts + 1) + " of " + retries);
      if (realPaymentGateway.processPayment()) {
        return true;
      }
      attempts++;
      System.out.println("[PROXY] Retrying payment...");
    }
    System.out.println("[PROXY] All payment attempts failed.");
    return false;
  }
}
