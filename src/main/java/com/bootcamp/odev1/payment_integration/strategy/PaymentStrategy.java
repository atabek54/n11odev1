package com.bootcamp.odev1.payment_integration.strategy;

import java.math.BigDecimal;

public interface PaymentStrategy {
    void pay(BigDecimal amount);
    String getMethodName();
}