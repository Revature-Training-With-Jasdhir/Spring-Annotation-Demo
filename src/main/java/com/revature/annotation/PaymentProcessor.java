package com.revature.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentProcessor {
    private final Payment payment;

    @Autowired
    public PaymentProcessor(Payment payment){
        this.payment = payment;
    }

    public void processPayment(double amount){
        payment.pay(amount);
    }
    
}
