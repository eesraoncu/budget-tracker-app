# PRODUCT BACKLOG (ÜRÜN İŞ LİSTESİ)

## Deney Hipotezi
**"Eğer harcamaları kategorilere göre takip edersem, gereksiz harcamaları azaltarak günlük ortalama harcamamı %20 düşürebilirim."**

## Takip Modeli

### Nicel Ölçüm (ZORUNLU):
- Günlük harcama miktarı (TL cinsinden)

### Nitel Ölçüm:
- Bütçe kontrolü puanı (1-5 arası)
  - 1: Çok kötü kontrol
  - 2: Kötü kontrol
  - 3: Orta kontrol
  - 4: İyi kontrol
  - 5: Mükemmel kontrol

### Bağlamsal Veri:
- Harcama kategorisi (Yemek, Ulaşım, Eğlence, Eğitim, Giyim, Sağlık, Diğer)
- Harcama yeri (Ev, Kütüphane, Kampüs, Dışarı vb.)

### Yansıma (Reflection):
- Günlük kısa not alanı

---

## Product Backlog Items

| ID | User Story (Kullanıcı Hikayesi) | Öncelik | Efor (SP) | Kabul Kriteri |
|----|--------------------------------|---------|-----------|---------------|
| **PB1** | Bir kullanıcı olarak günlük harcama miktarını girmek istiyorum. | Yüksek | 3 | Sayısal veri (TL) kaydedilmelidir. Pozitif değer kontrolü yapılmalıdır. |
| **PB2** | Bir kullanıcı olarak bütçe kontrolü puanını seçmek istiyorum. | Yüksek | 2 | 1-5 arası puan seçilebilmelidir. Radio button veya benzeri bir arayüz kullanılmalıdır. |
| **PB3** | Bir kullanıcı olarak harcama kategorisini seçmek istiyorum. | Yüksek | 2 | Dropdown/AutoComplete menüden seçim yapılabilmelidir. Önceden tanımlı kategoriler olmalıdır. |
| **PB4** | Bir kullanıcı olarak harcama yerini girmek istiyorum. | Orta | 2 | Metin girişi yapılabilmelidir. İsteğe bağlı alan olmalıdır. |
| **PB5** | Bir kullanıcı olarak günlük not/yansıma eklemek istiyorum. | Orta | 1 | Çok satırlı metin girişi yapılabilmelidir. İsteğe bağlı alan olmalıdır. |
| **PB6** | Bir kullanıcı olarak verilerin veritabanında saklanmasını istiyorum. | Yüksek | 5 | Room Database kullanılmalıdır. Veriler kalıcı olarak saklanmalıdır. |
| **PB7** | Bir kullanıcı olarak 14 günlük harcama listesini görüntülemek istiyorum. | Orta | 3 | RecyclerView ile liste gösterilmelidir. Tüm veri alanları görüntülenmelidir. |
| **PB8** | Bir kullanıcı olarak 14 günlük toplam harcamamı görmek istiyorum. | Yüksek | 2 | Otomatik hesaplanmalı ve gösterilmelidir. |
| **PB9** | Bir kullanıcı olarak ortalama günlük harcamamı görmek istiyorum. | Yüksek | 2 | Otomatik hesaplanmalı ve gösterilmelidir. |
| **PB10** | Bir kullanıcı olarak ortalama bütçe kontrolü puanımı görmek istiyorum. | Orta | 2 | Otomatik hesaplanmalı ve gösterilmelidir. |
| **PB11** | Bir kullanıcı olarak günlük harcama trendini çizgi grafik ile görmek istiyorum. | Yüksek | 5 | 14 günlük veri çizgi grafik olarak gösterilmelidir. |
| **PB12** | Bir kullanıcı olarak kategori bazlı harcamaları bar grafik ile görmek istiyorum. | Yüksek | 5 | Kategorilere göre toplam harcamalar bar grafik olarak gösterilmelidir. |
| **PB13** | Bir kullanıcı olarak günlük harcama yoğunluğunu ısı haritası ile görmek istiyorum. | Orta | 5 | 14 günlük veri ısı haritası olarak gösterilmelidir. |
| **PB14** | Bir kullanıcı olarak hipotez değerlendirmesi ve içgörüler görmek istiyorum. | Orta | 3 | Otomatik hesaplanan içgörüler gösterilmelidir. Hipotez değerlendirmesi yapılmalıdır. |
| **PB15** | Bir kullanıcı olarak aynı gün için mevcut kaydı güncelleyebilmek istiyorum. | Düşük | 2 | Aynı gün için tekrar kayıt yapılırsa mevcut kayıt güncellenmelidir. |

---

## Önceliklendirme Kriterleri
- **Yüksek:** Temel fonksiyonellik, hipotez testi için gerekli
- **Orta:** Kullanıcı deneyimini iyileştiren özellikler
- **Düşük:** İsteğe bağlı, nice-to-have özellikler

## Efor Tahmini (Story Points)
- 1 SP: Çok basit, 1-2 saat
- 2 SP: Basit, yarım gün
- 3 SP: Orta, 1 gün
- 5 SP: Karmaşık, 2-3 gün