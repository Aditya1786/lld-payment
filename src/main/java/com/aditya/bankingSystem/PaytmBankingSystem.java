package com.aditya.bankingSystem;

public class PaytmBankingSystem implements BankingSystem {

  @Override
  public boolean processPayment(double amount) throws Exception {
    // Simulate payment processing logic
    System.out.println("Processing payment of " + amount + " through Paytm.");

    // Simulating 70% success rate
    return Math.random() < 0.7;
  }
}
