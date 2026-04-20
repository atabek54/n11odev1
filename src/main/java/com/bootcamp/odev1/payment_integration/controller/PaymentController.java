package com.bootcamp.odev1.payment_integration.controller;

import com.bootcamp.odev1.payment_integration.model.PaymentRequest;
import com.bootcamp.odev1.payment_integration.service.PaymentProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Spring'e bu sınıfın bir Web API olduğunu söyler
@RequestMapping("/api/payments") // Ana URL yolunu belirler
public class PaymentController {

    private final PaymentProcessor paymentProcessor;

    @Autowired // Servis sınıfını otomatik bağlar
    public PaymentController(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    @PostMapping("/pay") // POST isteğini karşılar: /api/payments/pay
    public ResponseEntity<String> pay(@RequestBody PaymentRequest request) {
        try {
            paymentProcessor.processPayment(request);
            return ResponseEntity.ok("Ödeme işlemi başarıyla tamamlandı.");
        } catch (IllegalArgumentException e) {
            // Yanlış ödeme yöntemi gönderilirse 400 hatası döner
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Bir hata oluştu: " + e.getMessage());
        }
    }
}