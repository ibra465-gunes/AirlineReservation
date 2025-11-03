# ✈️ AirlineReservation – Thread Senkronizasyonlu Uçak Rezervasyon Sistemi (Java Console)

Bu proje, Java'da çoklu thread ve semaphore kullanarak uçak koltuk rezervasyon işlemlerini simüle eder. Reader-Writer problemi temel alınarak geliştirilen sistem, aynı anda birden fazla okuma işlemini desteklerken yazma işlemlerini senkronize şekilde yürütür. Konsol çıktısı üzerinden koltuk durumu görsel olarak sunulur.

> 📅 Proje tarihi: Temmuz 2024

---

## 🧠 Teknik Açıklama

- **Reader-Writer Problemi**: Aynı anda birden fazla thread koltuk durumunu sorgulayabilir (Reader), ancak rezervasyon veya iptal işlemleri (Writer) tekil ve senkronize şekilde yapılır.
- **Semaphore Kullanımı**:
  - `writeSemaphore`: Writer işlemleri sırasında diğer Writer ve Reader thread'lerini bekletir.
  - `readSemaphore`: Aynı anda en fazla 3 Reader thread’in çalışmasına izin verir.
- **Veri Tutarlılığı**: `readerCount` ile aktif Reader sayısı takip edilir, ilk Reader geldiğinde Writer engellenir. Son Reader çıktığında Writer serbest bırakılır.
- **Koltuk Durumu**: Konsolda 10 koltuk için 0 (boş) ve 1 (dolu) şeklinde görsel çıktı sunulur.

---

## 🎬 Senaryo Akışı

- Reader1, Reader2 ve Reader3 aynı anda koltuk durumunu sorgular.
- Writer2, 5 numaralı koltuğu başarıyla ayırtır.
- Writer1, aynı koltuğu ayırtmak ister ama başarısız olur.
- Writer3, 5 numaralı koltuğu iptal eder.
- Writer4, iptal edilen koltuğu başarıyla ayırtır.
- Reader4, güncel koltuk durumunu görüntüler.

---

## ⚙️ Thread ve Semaphore Yapısı

| Yapı              | Açıklama                                                                 |
|-------------------|--------------------------------------------------------------------------|
| `writeSemaphore`  | Writer işlemleri sırasında diğer thread'leri bekletir                    |
| `readSemaphore`   | Aynı anda en fazla 3 Reader thread’in çalışmasına izin verir             |
| `readerCount`     | Aktif Reader sayısını takip eder, ilk Reader geldiğinde Writer’ı engeller |
| `synchronized`    | Reader sayısını tutarlı şekilde artırıp azaltmak için kullanılır         |

---

## 📸 Konsol Çıktısı

![Konsol Çıktısı](screenshots/console.png)

> Görselde senkronize çalışan Reader ve Writer thread’lerinin çıktısı yer almaktadır.

---

## 🗂️ Proje Yapısı

```
/src
  └── AirlineReservation.java       # Ana sınıf ve main metodu
  └── QueryReservation.java         # Koltuk sorgulama işlemi (Reader)
  └── MakeReservation.java          # Rezervasyon işlemi (Writer)
  └── CancelReservation.java        # Rezervasyon iptali (Writer)
/screenshots
  └── console.png
README.md
LICENSE
```

---

## 🚀 Çalıştırma

```bash
javac src/AirlineReservation.java
java src.AirlineReservation
```

> Not: Java 8+ veya üzeri önerilir. Konsol üzerinden çıktı alınır, GUI bulunmamaktadır.

---

## 📄 Lisans

MIT Lisansı – Dilediğiniz gibi kullanabilir, geliştirebilir ve paylaşabilirsiniz.
```

---
