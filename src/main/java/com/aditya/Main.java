package com.aditya;

import com.aditya.gateway.GatewayType;
import com.aditya.payment.PaymentController;
import com.aditya.payment.PaymentRequest;

class Main {
  public static void main(String[] args) {
    System.out.println("Welcome to Payment Gateway!");
    PaymentRequest paymentRequest = new PaymentRequest("Aditya", "Vinayak", "INR", 1000, GatewayType.PAYTM);
    System.out.println("--------------------------------");
    boolean paymentStatus = PaymentController.getInstance().handlePayment(paymentRequest);
    System.out.println("Payment Status: " + (paymentStatus ? "Success" : "Failure"));
    System.out.println("--------------------------------");


    PaymentRequest paymentRequest2 = new PaymentRequest("Aditya", "Vinayak", "USD", 2000, GatewayType.RAZORPAY);
    System.out.println("--------------------------------");
    boolean paymentStatus2 = PaymentController.getInstance().handlePayment(paymentRequest2);
    System.out.println("Payment Status: " + (paymentStatus2 ? "Success" : "Failure"));
    System.out.println("--------------------------------");
  }
}
