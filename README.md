# 🎓 Java ile Nesne Yönelimli Üniversite Otomasyon Sistemi

Bu proje; Java programlama dili kullanılarak, Nesne Yönelimli Programlama (OOP) ilkelerine, kalıtım hiyerarşilerine ve ilişkisel nesne dizilerine (Object Arrays) uygun şekilde geliştirilmiş bir **Üniversite Akademik Yönetim Sistemi** simülasyonudur. Sistem; fakülte/bölüm yapılarını, öğrencileri ve ders kategorilerini dinamik bir konsol arayüzü (CLI) üzerinden yönetir.

---

##  Sınıf Mimarisi ve OOP Prensipleri

Proje, yazılım mühendisliği standartlarında şu OOP temelleri üzerine inşa edilmiştir:

### 1. Kalıtım Hiyerarşisi (Inheritance)
* **`DERS.java` (Superclass):** Sistemdeki tüm derslerin sahip olması gereken ortak öznitelikleri (`bolNo`, `dersAd`) tanımlayan temel sınıftır.
* **`TEORIKDERS.java` & `PRATIKDERS.java` (Subclasses):** `DERS` sınıfından miras alarak türetilmiştir. Derslerin kredilerini, otomatik artan benzersiz kimlik numaralarını (`dersID`) ve dersin işleniş durumunu (`durum`) özelleştirerek polimorfik yapıya altyapı hazırlar.

### 2. Kompozisyon ve Kapsülleme (Composition & Encapsulation)
* **`OGRENCI.java`**: Öğrencilerin ad, soyad, sınıf ve sistem kimlik kodlarını güvenli bir şekilde saklar.
* **`BOLUM.java`**: İlişkisel veri tabanı tablolarına benzer şekilde, bünyesinde `OGRENCI[]`, `TEORIKDERS[]` ve `PRATIKDERS[]` nesne dizilerini barındırır. Nesnelerin birbiri içerisindeki sahiplik ilişkisini (Has-A ilişkisi) yönetir.
* Tüm sınıflarda niteliklerin doğrudan dışarıdan değiştirilmesini engellemek amacıyla **kapsülleme (Encapsulation)** kuralları uygulanmış, verilere erişim `Getter/Setter` metotları ile sınırlandırılmıştır.

---

##  Fonksiyonel Özellikler

* **Dinamik Akademik Giriş:** Program başlatıldığında kullanıcıdan dinamik olarak bölüm sayısı, bölüme ait öğrenci kapasitesi ve ders sayıları alınarak bellek (Heap) üzerinde esnek diziler oluşturulur.
* **Akıllı Ders Filtreleme & Arama:** Kullanıcı konsol üzerinden belirli bir ders adını arattığında, sistem tüm kayıtlı bölümleri ve bu bölümlerin altındaki teorik/pratik ders dizilerini tarayarak eşleşen dersin kredisini, ID'sini ve ait olduğu bölüm bilgilerini raporlar.

---

##  Derleme ve Çalıştırma Talimatı

Uygulama herhangi bir harici kütüphaneye veya veri dosyasına ihtiyaç duymaz, standart Java ortamında doğrudan çalıştırılabilir.

1. Bu depoyu yerel bilgisayarınıza indirin veya klonlayın.
2. Tüm `.java` dosyalarının aynı dizinde (klasörde) olduğundan emin olun.
3. Terminal veya Komut İstemi'ni (CMD) açarak ilgili dizine geçiş yapın.
4. Kaynak kodları derlemek için şu komutu çalıştırın:
   ```bash
   javac MYPACKAGE/*.java
