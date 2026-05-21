# 🏦 ParaBank API Test Automation

Bu proje, [ParaBank](https://parabank.parasoft.com/) örnek bankacılık sisteminin API uç noktalarını (endpoints) test etmek için geliştirilmiş uçtan uca (E2E) bir test otomasyon çatısıdır.

## 🚀 Hızlı Bakış

Kullanıcı girişi, hesap sorgulama ve para transferi gibi temel bankacılık işlemleri otomatikleştirilmiştir. Proje; dışarıdan yapılandırılabilir, testlerin birbirine veri aktarabildiği (dinamik) ve nesne yönelimli (POJO) bir mimari üzerine inşa edilmiştir.

## 🛠️ Kullanılan Teknolojiler

- **Dil:** Java 21
- **API İstemcisi:** RestAssured
- **Test Çerçevesi:** TestNG
- **Bağımlılık Yönetimi:** Maven
- **Veri Bağlama & Optimizasyon:** Jackson & Lombok

## ⚙️ Kurulum

1. Repoyu bilgisayarına klonla.
2. IDE'ni (IntelliJ IDEA, Eclipse vb.) kullanarak projeyi aç.
3. Maven bağımlılıklarını yüklemek için terminalde şu komutu çalıştır:

```bash
mvn clean install -DskipTests
```

## 🎯 Test Senaryoları

Sistemdeki testler, gerçek bir kullanıcı deneyimini taklit etmek için birbirine zincirleme bağlı çalışır. Örneğin Login'den dönen Müşteri ID'si, Transfer testinde kullanılır.

- `TC-01`: Kullanıcı yetkilendirme ve giriş yapma (Login).
- `TC-02`: Müşteri bilgilerini çekme ve model üzerinden doğrulama.
- `TC-03`: Müşteriye ait hesapların listesini alma.
- `TC-04`: Seçilen bir hesabın bakiye ve tür detaylarını doğrulama.
- `TC-05`: İlgili hesabın işlem geçmişini (Transactions) sorgulama.
- `TC-06`: Sorgu parametreleri kullanarak iki hesap arası para transferi (POST) gerçekleştirme.

## 🏗️ Proje Mimarisi

- `base/`: Tüm testlerin miras aldığı, temel URL ve kurulum ayarlarını içerir.
- `models/`: JSON yanıtlarını (response) Java nesnelerine dönüştürmek için kullanılan POJO sınıflarını barındırır.
- `utils/`: `config.properties` gibi dış ayar dosyalarından veri okuyan yardımcı araçları içerir.
- `tests/`: Servislere istek atılan ve Assertion (doğrulama) işlemlerinin yapıldığı ana test sınıflarıdır.

## ▶️ Çalıştırma

### Seçenek 1: TestNG XML (Önerilen)

Proje kök dizinindeki `testng.xml` dosyasına IDE üzerinden sağ tıklayıp **Run** diyerek testleri belirlenen senaryo sırasına göre hatasız koşturabilirsin.

### Seçenek 2: Maven Komutu

Terminal üzerinden tüm test setini tek bir komutla tetiklemek için:

```bash
mvn clean test
```

