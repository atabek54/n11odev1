package com.bootcamp.odev1.payment_integration.service;

import com.bootcamp.odev1.payment_integration.model.PaymentRequest;
import com.bootcamp.odev1.payment_integration.strategy.PaymentStrategy;
import com.bootcamp.odev1.payment_integration.strategy.PaymentStrategyFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentProcessor {

    private final PaymentStrategyFactory factory;

    @Autowired
    public PaymentProcessor(PaymentStrategyFactory factory) {
        this.factory = factory;
    }

    public void processPayment(PaymentRequest request) {
        // Doğru stratejiyi fabrikadan al ve ödemeyi gerçekleştir
        PaymentStrategy strategy = factory.getStrategy(request.getPaymentMethod());
        strategy.pay(request.getAmount());
    }
}