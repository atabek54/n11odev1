package com.bootcamp.odev1.payment_integration.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class CreditCardPayment implements com.bootcamp.odev1.payment_integration.strategy.PaymentStrategy {

    @Override
    public void pay(BigDecimal amount) {
        // Gerçek bir sistemde burada banka API'sine istek atılır
        System.out.println(amount + " TL Kredi Kartı ile başarıyla tahsil edildi.");
    }

    @Override
    public String getMethodName() {
        return "CREDIT_CARD";
    }
}