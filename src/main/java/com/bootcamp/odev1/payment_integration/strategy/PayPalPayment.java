package com.bootcamp.odev1.payment_integration.strategy;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class PayPalPayment implements PaymentStrategy {

    @Override
    public void pay(BigDecimal amount) {
        // PayPal API entegrasyon kodları burada olur
        System.out.println(amount + " TL PayPal hesabı üzerinden başarıyla ödendi.");
    }

    @Override
    public String getMethodName() {
        return "PAYPAL";
    }
}