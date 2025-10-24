package com.aditya.gateway;

import com.aditya.payment.PaymentRequest;

public class GatewayFactory {
  // singleton class
  private static GatewayFactory instance = null;

  private GatewayFactory() {}

  public static GatewayFactory getInstance() {
    if (instance == null) {
      instance = new GatewayFactory();
    }
    return instance;
  }

  public PaymentGatewayProxy createGateway(PaymentRequest paymentRequest) {
    PaymentGateway paymentGateway = null;
    if (paymentRequest.getGatewayType() == GatewayType.PAYTM) {
      paymentGateway = new PaytmGateway(paymentRequest);
    } else if (paymentRequest.getGatewayType() == GatewayType.RAZORPAY) {
      paymentGateway = new RazorpayGateway(paymentRequest);
    }
    return new PaymentGatewayProxy(paymentGateway, 3);
  }
}
