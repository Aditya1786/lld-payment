package com.aditya.bankingSystem;

public class RazorpayBankingSystem implements BankingSystem {

  @Override
  public boolean processPayment(double amount) throws Exception {
    // Simulate payment processing logic
    System.out.println("Processing payment of " + amount + " through Razorpay.");

    // Simulating 20% success rate
    return Math.random() < 0.2;
  }
}
