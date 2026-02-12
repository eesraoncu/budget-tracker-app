# UYGULAMA BİLGİLERİ VE DEMO

## Uygulama Adı
**BudgetWise - 14 Günlük Kişisel Harcama ve Tasarruf Takibi**

## Uygulama Bilgileri

### Teknik Detaylar
- **Platform:** Android
- **Minimum SDK:** 24 (Android 7.0)
- **Target SDK:** 36 (Android 14)
- **Programlama Dili:** Java
- **Veritabanı:** Room Database (SQLite)
- **Mimari:** MVC Pattern
- **UI Framework:** Material Design 3

### Uygulama Özellikleri
- ✅ Günlük harcama girişi
- ✅ Kategori bazlı takip (Yemek, Ulaşım, Eğlence, Eğitim, Giyim, Sağlık, Diğer)
- ✅ Bütçe kontrolü puanı (1-5)
- ✅ Harcama yeri takibi
- ✅ Günlük not/yansıma alanı
- ✅ 14 günlük veri listesi
- ✅ Çizgi grafik (günlük trend)
- ✅ Bar grafik (kategori bazlı)
- ✅ Isı haritası (günlük yoğunluk)
- ✅ Otomatik istatistikler ve içgörüler
- ✅ Hipotez değerlendirmesi

## Kurulum ve Çalıştırma

### Gereksinimler
- Android Studio (Arctic Fox veya üzeri)
- JDK 11 veya üzeri
- Android SDK 24-36
- Gradle 8.13

### Kurulum Adımları
1. Android Studio'yu açın
2. "Open an Existing Project" seçin
3. `BudgetTrackerApp` klasörünü seçin
4. Gradle sync yapın (otomatik olabilir)
5. Uygulamayı çalıştırın (Run > Run 'app')

## Demo Senaryosu

### Senaryo 1: İlk Kullanım ve Veri Girişi
1. Uygulama açıldığında ana ekran görüntülenir
2. Kullanıcı günlük harcama bilgilerini girer:
   - Harcama miktarı: 50.00 TL
   - Bütçe puanı: 4 (seçilir)
   - Kategori: Yemek (seçilir)
   - Harcama yeri: Kampüs
   - Not: Öğle yemeği
3. "Kaydet" butonuna tıklanır
4. Veri kaydedilir ve istatistikler güncellenir

### Senaryo 2: Veri Listesi Görüntüleme
1. Ana ekranda "Verileri Görüntüle" butonuna tıklanır
2. ExpenseListActivity açılır
3. 14 günlük veriler listelenir
4. Her kayıt için:
   - Tarih
   - Harcama miktarı (renkli badge)
   - Kategori (chip)
   - Yer
   - Bütçe puanı
   - Not (varsa)

### Senaryo 3: Grafik Görüntüleme
1. Ana ekranda "Grafikler" butonuna tıklanır
2. ChartsActivity açılır
3. Üç farklı grafik görüntülenir:
   - **Çizgi Grafik:** 14 günlük günlük harcama trendi
   - **Bar Grafik:** Kategori bazlı toplam harcamalar
   - **Isı Haritası:** Günlük harcama yoğunluğu
4. İçgörüler bölümünde analiz sonuçları görüntülenir

### Senaryo 4: Hipotez Testi
1. 14 gün boyunca veri girişi yapılır
2. Her gün için:
   - Harcama miktarı girilir
   - Kategori seçilir
   - Bütçe puanı verilir
3. Grafikler ekranında sonuçlar görüntülenir
4. İçgörüler bölümünde hipotez değerlendirmesi okunur

## Ekran Görüntüleri

### Ana Ekran (BudgetTrackerActivity)
- Modern header kartı
- Harcama girişi formu
- İstatistikler kartı
- Navigasyon butonları

### Veri Listesi (ExpenseListActivity)
- Modern kart tasarımı
- Renkli miktar badge'leri
- Kategori chip'leri
- Extended FAB

### Grafikler (ChartsActivity)
- Çizgi grafik kartı
- Bar grafik kartı
- Isı haritası kartı
- İçgörüler kartı

## Test Verileri

### Örnek 14 Günlük Veri Seti
```
Gün 1: 75 TL, Yemek, Kampüs, Puan: 3
Gün 2: 120 TL, Eğlence, Dışarı, Puan: 2
Gün 3: 45 TL, Ulaşım, Kampüs, Puan: 4
Gün 4: 90 TL, Yemek, Ev, Puan: 3
Gün 5: 60 TL, Eğitim, Kütüphane, Puan: 4
...
```

## Bilinen Sorunlar
- Yok (tüm özellikler çalışıyor)

## Gelecek Geliştirmeler
- Bütçe limiti belirleme
- Harcama uyarıları
- Veri export (CSV, PDF)
- Çoklu kullanıcı desteği
- Bulut senkronizasyonu

---
**Not:** Bu uygulama Scrum metodolojisi kullanılarak 2 sprint'te geliştirilmiştir.

