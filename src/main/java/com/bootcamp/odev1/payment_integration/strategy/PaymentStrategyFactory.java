package com.bootcamp.odev1.payment_integration.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class PaymentStrategyFactory {

    private final Map<String, PaymentStrategy> strategies = new HashMap<>();

    @Autowired
    public PaymentStrategyFactory(List<PaymentStrategy> paymentStrategies) {
        // Spring, PaymentStrategy arayüzünü uygulayan tüm sınıfları bu listeye enjekte eder.
        for (PaymentStrategy strategy : paymentStrategies) {
            strategies.put(strategy.getMethodName(), strategy);
        }
    }

    public PaymentStrategy getStrategy(String methodName) {
        PaymentStrategy strategy = strategies.get(methodName);
        if (strategy == null) {
            throw new IllegalArgumentException("Geçersiz veya desteklenmeyen ödeme yöntemi: " + methodName);
        }
        return strategy;
    }
}