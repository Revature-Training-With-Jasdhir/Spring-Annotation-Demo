package com.revature.annotation;

import org.springframework.stereotype.Component;

@Component("credidCardPayment")
public class CreditCardPayment implements Payment{

    @Override
    public void pay(double amount) {
        System.out.println("Credit Card Payment: " + amount);
        // throw new UnsupportedOperationException("Unimplemented method 'pay'");
    }
    
}
