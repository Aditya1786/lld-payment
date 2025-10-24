package com.aditya.payment;

import com.aditya.gateway.GatewayFactory;
import com.aditya.gateway.GatewayType;
import com.aditya.gateway.PaymentGatewayProxy;

public class PaymentController {
    private static PaymentController instance = null;
    private final PaymentService paymentService;
    private PaymentController() {
        this.paymentService = PaymentService.getInstance();
    }
    public static PaymentController getInstance() {
        if (instance == null) {
            instance = new PaymentController();
        }
        return instance;
    }

    public boolean handlePayment(PaymentRequest paymentRequest) {
        PaymentGatewayProxy paymentGatewayProxy = GatewayFactory.getInstance().createGateway(paymentRequest);
        paymentService.setPaymentGatewayProxy(paymentGatewayProxy);
        return paymentService.processPayment(paymentRequest);
    }
}
