package com.bootcamp.odev1.payment_integration.model;

import java.math.BigDecimal;

public class PaymentRequest {
    private BigDecimal amount;
    private String paymentMethod; // Örn: "CREDIT_CARD", "PAYPAL"

    // Getter ve Setter'lar
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
}