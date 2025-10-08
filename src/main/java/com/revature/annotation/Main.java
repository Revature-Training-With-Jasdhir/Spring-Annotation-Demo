package com.revature.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        PaymentProcessor paymentProcessor = context.getBean(PaymentProcessor.class);

        paymentProcessor.processPayment(567);
    }
}