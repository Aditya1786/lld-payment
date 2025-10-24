package com.aditya.payment;

import com.aditya.gateway.PaymentGatewayProxy;

public class PaymentService {
  private static PaymentService instance = null;

  private PaymentService() {}

  public static PaymentService getInstance() {
    if (instance == null) {
      instance = new PaymentService();
    }
    return instance;
  }

  PaymentGatewayProxy paymentGatewayProxy;

  public void setPaymentGatewayProxy(PaymentGatewayProxy paymentGatewayProxy) {
    this.paymentGatewayProxy = paymentGatewayProxy;
  }

  public boolean processPayment(PaymentRequest paymentRequest) {
    if (paymentGatewayProxy == null) {
      throw new IllegalStateException("[PaymentService] PaymentGatewayProxy is not set.");
    }
    return paymentGatewayProxy.processPayment();
  }
}
