# BudgetWise

> **[Türkçe](#turkce)** | **[English](#english)**

---

<a name="turkce"></a>

## 🇹🇷 Türkçe

### Hakkında

**BudgetWise**, 14 günlük kişisel harcama ve tasarruf takibi yapmanızı sağlayan bir Android uygulamasıdır. Günlük harcamalarınızı kategorilere ayırarak kaydedebilir, bütçe kontrol skorunuzu takip edebilir ve görsel grafikler ile harcama alışkanlıklarınızı analiz edebilirsiniz.

Bu proje, **Yazılım Proje Yönetimi** dersi kapsamında **Scrum** metodolojisi kullanılarak 2 sprint süresinde geliştirilmiştir.

### Özellikler

- **Günlük Harcama Girişi** -- Tutar (TL), kategori, konum ve not bilgileriyle harcama kaydı
- **Bütçe Kontrol Skoru** -- Her gün için 1-5 arası bütçe kontrol puanı
- **Günde Tek Kayıt** -- Aynı gün için giriş yapıldığında mevcut kayıt güncellenir
- **14 Günlük İstatistikler** -- Toplam harcama, günlük ortalama ve ortalama bütçe skoru
- **Harcama Listesi** -- Son 14 günün detaylı harcama listesi
- **Grafikler**
  - Çizgi grafik: Günlük harcama trendi
  - Çubuk grafik: Kategorilere göre harcama dağılımı
  - Isı haritası: Günlük harcama yoğunluğu
- **Analiz ve Öneriler** -- Skor bazlı geri bildirim ve tasarruf önerileri

### Kategoriler

| Kategori | Açıklama |
|----------|----------|
| Yemek | Yiyecek ve içecek harcamaları |
| Ulaşım | Toplu taşıma, yakıt, taksi vb. |
| Eğlence | Sinema, konser, aktiviteler |
| Eğitim | Kitap, kurs, eğitim materyalleri |
| Giyim | Kıyafet ve aksesuar |
| Sağlık | İlaç, doktor, sağlık harcamaları |
| Diğer | Diğer tüm harcamalar |

### Teknolojiler

| Bileşen | Teknoloji |
|---------|-----------|
| Platform | Android |
| Dil | Java 11 |
| Derleme Sistemi | Gradle 8.13 (Kotlin DSL) |
| Arayüz | Material Design 3 |
| Veritabanı | Room (SQLite) |
| Min SDK | 24 (Android 7.0) |
| Hedef SDK | 36 |

### Kurulum

#### Gereksinimler

- Android Studio (Arctic Fox veya daha yeni)
- JDK 11+
- Android SDK (API 24-36)

#### Adımlar

1. Repoyu klonlayın:

```bash
git clone https://github.com/kullanici-adi/BudgetTrackerApp.git
```

2. **Android Studio** ile `BudgetTrackerApp/BudgetTrackerApp` klasörünü açın.
3. Gradle senkronizasyonunun tamamlanmasını bekleyin.
4. Bir emülatör oluşturun veya fiziksel cihazınızı USB debugging ile bağlayın.
5. **Run > Run 'app'** ile uygulamayı çalıştırın.

### Proje Yapısı

```
BudgetTrackerApp/
├── app/
│   └── src/main/
│       ├── java/com/example/budgettracker/
│       │   ├── BudgetTrackerActivity.java    # Ana ekran
│       │   ├── ExpenseListActivity.java      # Harcama listesi
│       │   ├── ChartsActivity.java           # Grafikler ekranı
│       │   ├── LineChartView.java            # Çizgi grafik
│       │   ├── BarChartView.java             # Çubuk grafik
│       │   ├── HeatMapView.java              # Isı haritası
│       │   └── data/
│       │       ├── AppDatabase.java          # Room veritabanı
│       │       ├── Expense.java              # Harcama entity
│       │       ├── ExpenseDao.java           # Veri erişim katmanı
│       │       └── DateConverter.java        # Tarih dönüştürücü
│       └── res/                              # Görünümler ve kaynaklar
├── Ekip_BudgetTracker_Final_Raporu/          # Scrum dokümantasyonu
│   ├── 01_Project_Charter/
│   ├── 02_Product_Backlog/
│   ├── 03_Sprint_1_Ciktilari/
│   ├── 04_Sprint_2_Ciktilari/
│   └── 05_Uygulama_Link_veya_Demo/
├── build.gradle.kts
└── settings.gradle.kts
```

### Veritabanı

Uygulama **Room** (SQLite) kullanarak verileri yerel olarak depolar. İnternet bağlantısı gerektirmez.

| Alan | Tip | Açıklama |
|------|-----|----------|
| id | long | Birincil anahtar (otomatik) |
| amount | double | Harcama tutarı (TL) |
| budgetScore | int | Bütçe kontrol skoru (1-5) |
| category | String | Harcama kategorisi |
| location | String | Harcama yeri |
| date | Date | Tarih |
| note | String | Opsiyonel not |

---

<a name="english"></a>

## 🇬🇧 English

### About

**BudgetWise** is an Android application that allows you to track your personal expenses and savings over a 14-day period. You can log daily expenses by category, monitor your budget control score, and analyze your spending habits through visual charts.

This project was developed using **Scrum** methodology in 2 sprints as part of a **Software Project Management** course.

### Features

- **Daily Expense Entry** -- Record expenses with amount (TL), category, location, and notes
- **Budget Control Score** -- Rate your daily budget control from 1 to 5
- **One Record Per Day** -- Existing records are updated when entering data for the same day
- **14-Day Statistics** -- Total spending, daily average, and average budget score
- **Expense List** -- Detailed list of the last 14 days of expenses
- **Charts**
  - Line chart: Daily spending trend
  - Bar chart: Spending distribution by category
  - Heat map: Daily spending intensity
- **Insights & Recommendations** -- Score-based feedback and savings suggestions

### Categories

| Category | Description |
|----------|-------------|
| Yemek (Food) | Food and beverage expenses |
| Ulasim (Transport) | Public transit, fuel, taxi, etc. |
| Eglence (Entertainment) | Cinema, concerts, activities |
| Egitim (Education) | Books, courses, study materials |
| Giyim (Clothing) | Apparel and accessories |
| Saglik (Health) | Medicine, doctor, health expenses |
| Diger (Other) | All other expenses |

### Tech Stack

| Component | Technology |
|-----------|------------|
| Platform | Android |
| Language | Java 11 |
| Build System | Gradle 8.13 (Kotlin DSL) |
| UI | Material Design 3 |
| Database | Room (SQLite) |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 36 |

### Installation

#### Requirements

- Android Studio (Arctic Fox or newer)
- JDK 11+
- Android SDK (API 24-36)

#### Steps

1. Clone the repository:

```bash
git clone https://github.com/username/BudgetTrackerApp.git
```

2. Open the `BudgetTrackerApp/BudgetTrackerApp` folder with **Android Studio**.
3. Wait for Gradle sync to complete.
4. Create an emulator or connect your physical device with USB debugging enabled.
5. Run the app via **Run > Run 'app'**.

### Project Structure

```
BudgetTrackerApp/
├── app/
│   └── src/main/
│       ├── java/com/example/budgettracker/
│       │   ├── BudgetTrackerActivity.java    # Main screen
│       │   ├── ExpenseListActivity.java      # Expense list
│       │   ├── ChartsActivity.java           # Charts screen
│       │   ├── LineChartView.java            # Line chart
│       │   ├── BarChartView.java             # Bar chart
│       │   ├── HeatMapView.java              # Heat map
│       │   └── data/
│       │       ├── AppDatabase.java          # Room database
│       │       ├── Expense.java              # Expense entity
│       │       ├── ExpenseDao.java           # Data access layer
│       │       └── DateConverter.java        # Date converter
│       └── res/                              # Layouts and resources
├── Ekip_BudgetTracker_Final_Raporu/          # Scrum documentation
│   ├── 01_Project_Charter/
│   ├── 02_Product_Backlog/
│   ├── 03_Sprint_1_Ciktilari/
│   ├── 04_Sprint_2_Ciktilari/
│   └── 05_Uygulama_Link_veya_Demo/
├── build.gradle.kts
└── settings.gradle.kts
```

### Database

The app stores data locally using **Room** (SQLite). No internet connection is required.

| Field | Type | Description |
|-------|------|-------------|
| id | long | Primary key (auto-generated) |
| amount | double | Expense amount (TL) |
| budgetScore | int | Budget control score (1-5) |
| category | String | Expense category |
| location | String | Expense location |
| date | Date | Date |
| note | String | Optional note |

### Dependencies

| Dependency | Version | Purpose |
|------------|---------|---------|
| androidx.appcompat | 1.7.1 | Backward-compatible UI |
| com.google.android.material | 1.13.0 | Material Design components |
| androidx.room | 2.6.1 | Local database (SQLite) |
| androidx.recyclerview | 1.4.0 | List display |
| androidx.cardview | 1.0.0 | Card UI elements |
| androidx.constraintlayout | 2.2.1 | Flexible layouts |
| androidx.viewpager2 | 1.1.0 | Swipeable views |

---

## License

This project was developed for educational purposes.

## Contributors

Developed as a team project for the Software Project Management course using Scrum methodology.
