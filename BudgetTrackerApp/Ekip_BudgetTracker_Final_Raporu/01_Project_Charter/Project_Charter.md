# PROJECT CHARTER

## 1. Proje Adı
**BudgetWise - 14 Günlük Kişisel Harcama ve Tasarruf Takibi**

## 2. Proje Amacı
Üniversite öğrencilerinin günlük harcamalarını kategorize ederek takip etmelerini sağlamak ve harcama alışkanlıkları üzerine bir farkındalık yaratmak. Öğrencilerin bütçe kontrolü yaparak tasarruf alışkanlığı kazanmalarına yardımcı olmak.

## 3. Hedef Kullanıcı
- 18-25 yaş aralığındaki üniversite öğrencileri
- Harcamalarını kontrol altına almak isteyen genç yetişkinler
- Kişisel finans yönetimi konusunda bilinçlenmek isteyen bireyler

## 4. Paydaşlar
- **Ürün Sahibi (Product Owner):** Elvan Duman
- **Scrum Master:** Esra Öncü
- **Geliştirme Ekibi:** Beyza Nur Bostancıoğlu
- **Son Kullanıcılar:** 18-25 arasındaki gençler

## 5. Kapsam (Scope)

### Dahil Olanlar:
- ✅ Günlük harcama girişi (miktar, kategori, yer)
- ✅ Harcama kategorisi seçimi (Yemek, Ulaşım, Eğlence, Eğitim, Giyim, Sağlık, Diğer)
- ✅ Bütçe kontrolü puanı girişi (1-5 arası)
- ✅ 14 günlük harcama takibi
- ✅ Toplam bütçe gösterimi ve istatistikler
- ✅ Harcama grafikleri (Çizgi, Bar, Isı Haritası)
- ✅ Kategori bazlı analiz
- ✅ Günlük not/yansıma alanı

### Kapsam Dışı:
- ❌ Banka entegrasyonu
- ❌ Otomatik SMS okuma
- ❌ Yatırım danışmanlığı
- ❌ Yapay zeka öneri sistemi
- ❌ Çoklu kullanıcı desteği
- ❌ Bulut senkronizasyonu
- ❌ Mobil uygulama dışı platformlar (Web, Desktop)

## 6. Riskler

### Yüksek Risk:
1. **Kullanıcının verileri girmeyi unutması**
   - Etki: Veri eksikliği, analiz yapılamaması
   - Azaltma: Günlük hatırlatıcılar, basit arayüz

2. **Ekip üyeleri arasındaki görev dağılımı aksaklıkları**
   - Etki: Sprint hedeflerine ulaşılamaması
   - Azaltma: Düzenli Daily Scrum, net görev tanımları

### Orta Risk:
3. **Teknik zorluklar (Room Database, Grafik çizimi)**
   - Etki: Gecikmeler
   - Azaltma: Erken prototipleme, teknik araştırma

4. **Kullanıcı arayüzü karmaşıklığı**
   - Etki: Kullanıcı deneyimi sorunları
   - Azaltma: Kullanıcı testleri, basit tasarım prensipleri

### Düşük Risk:
5. **Android versiyonu uyumsuzlukları**
   - Etki: Bazı cihazlarda çalışmama
   - Azaltma: Geniş API seviyesi desteği (minSdk 24)

## 7. Başarı Kriterleri
- ✅ 14 günlük veri takibi başarıyla yapılabilmeli
- ✅ En az 3 farklı grafik türü gösterilmeli
- ✅ Kategori bazlı analiz yapılabilmeli
- ✅ Hipotez test edilebilmeli
- ✅ Uygulama stabil çalışmalı (crash olmamalı)

## 8. Zaman Çizelgesi
- **Toplam Süre:** 2 hafta
- **Sprint Sayısı:** 2
- **Sprint Süresi:** 1 hafta
- **Sprint 1:** 1. Hafta (Veri girişi ve temel altyapı)
- **Sprint 2:** 2. Hafta (Grafikler ve analiz)

## 9. Teknik Kısıtlar
- Android platformu (minSdk 24)
- Room Database kullanımı
- Manuel veri girişi (otomatik sensör yok)
- Offline çalışma (internet bağımlılığı yok)

## 10. Proje Ekibi
- **Product Owner:** Elvan Duman
- **Scrum Master:** Esra Öncü
- **Development Team:** Beyza Nur Bostancıoğlu