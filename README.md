💳 Payment Integration API & UI (SOLID Principles)
Bu proje, bir ödeme sistemi senaryosu üzerinden SOLID yazılım prensiplerinin (özellikle SRP ve OCP) ve Strategy Design Pattern'in uygulanmasını gösteren interaktif bir Spring Boot uygulamasıdır. Kullanıcılar bir arayüz üzerinden ödeme yöntemi seçebilir ve sistem mevcut kodu bozmadan bu yöntemi işleyebilir.

🛠️ Teknik Mimari ve Tasarım Kararları
Projede Strategy Design Pattern kullanılmıştır. Bu tercih, ödevin temel gereksinimi olan "mevcut yapıyı bozmadan genişletilebilirlik" hedefini karşılar.

1. Open/Closed Principle (OCP)
   Sistem gelişime açık, değişime kapalıdır.

Uygulanışı: Yeni bir ödeme yöntemi (örneğin: ApplePayPayment) eklemek için mevcut PaymentProcessor veya PaymentController sınıflarında tek bir satır kod değiştirilmez.

Sadece PaymentStrategy arayüzünü implement eden yeni bir sınıf eklenmesi yeterlidir. Spring'in bağımlılık enjeksiyonu ve PaymentStrategyFactory sayesinde sistem yeni yöntemi otomatik olarak tanır.

2. Single Responsibility Principle (SRP)
   Her sınıfın tek bir değişim nedeni ve sorumluluğu vardır.

PaymentStrategy Sınıfları: Sadece ilgili ödeme yönteminin (Kredi Kartı veya PayPal) iş mantığından sorumludur.

PaymentStrategyFactory: Yalnızca gelen isteğe göre doğru strateji nesnesini bulup getirmekten sorumludur.

PaymentProcessor: Sadece iş akışını (orkestrasyon) yönetir; ödemenin teknik detaylarını bilmez.

🖥️ Kullanıcı Arayüzü (UI)
Uygulama, backend ile tam entegre çalışan basit ve modern bir web arayüzüne sahiptir.

Dinamik Seçim: Dropdown menüsü üzerinden ödeme yöntemi seçilebilir.

Asenkron İletişim: JavaScript fetch API kullanılarak sayfa yenilenmeden backend'e istek atılır ve sonuç anlık olarak kullanıcıya gösterilir.

Statik Sunum: UI dosyaları Spring Boot'un statik içerik desteği (src/main/resources/static) üzerinden sunulmaktadır.

🚀 Başlatma ve Kullanım
Gereksinimler
Java 17 (veya 21)

Maven

Çalıştırma
Proje ana dizininde terminali açın:

Bash
mvn spring-boot:run
Tarayıcınızdan şu adrese gidin:

http://localhost:8080/index.html
API Testi (Alternatif)
Doğrudan API üzerinden test etmek isterseniz:

Bash
curl -X POST http://localhost:8080/api/payments/pay \
-H "Content-Type: application/json" \
-d '{"amount": 150.0, "paymentMethod": "PAYPAL"}'
