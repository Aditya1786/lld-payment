package com.aditya.payment;

import com.aditya.gateway.GatewayType;

public class PaymentRequest {

  private final String sender;
  private final String receiver;
  private final String currency;
  private final GatewayType gatewayType;
  private final double amount;

  public PaymentRequest(
      String sender, String receiver, String currency, double amount, GatewayType gatewayType) {
    this.gatewayType = gatewayType;
    this.sender = sender;
    this.receiver = receiver;
    this.currency = currency;
    this.amount = amount;
  }

  public String getSender() {
    return sender;
  }

  public String getReceiver() {
    return receiver;
  }

  public String getCurrency() {
    return currency;
  }

  public double getAmount() {
    return amount;
  }

  public GatewayType getGatewayType() {
    return gatewayType;
  }
}
