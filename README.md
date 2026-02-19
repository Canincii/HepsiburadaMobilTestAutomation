# Hepsiburada Mobil Test Otomasyonu

Hepsiburada Android/iOS uygulaması için **Appium 2.x** tabanlı mobil test otomasyon framework'ü.

## Teknolojiler

| Teknoloji | Versiyon |
|---|---|
| Java | 17 |
| Selenium | 4.27.0 |
| Appium Java Client | 9.3.0 |
| Cucumber | 7.20.1 |
| TestNG | 7.10.2 |
| Logback | 1.5.12 |
| Allure | 2.29.0 |

## Kurulum

### 1. Gereksinimler

```bash
# Java 17
brew install openjdk@17

# Maven
brew install maven

# Node.js (Appium için)
brew install node

# Appium 2
npm install -g appium
appium driver install uiautomator2

# iOS için (opsiyonel)
appium driver install xcuitest
```

### 2. Android Emülatör

```bash
# Ortam değişkenleri (~/.zshrc dosyasına ekleyin)
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/emulator
export PATH=$PATH:$ANDROID_HOME/platform-tools

# AVD oluşturma
sdkmanager "system-images;android-34;google_apis;arm64-v8a"
avdmanager create avd -n Pixel_6_API_34 -k "system-images;android-34;google_apis;arm64-v8a" -d "pixel_6"

# Emülatörü başlatma
emulator -avd Pixel_6_API_34
```

## Testleri Çalıştırma

```bash
# 1. Appium sunucusunu başlat
appium

# 2. Emülatörü başlat
emulator -avd Pixel_6_API_34

# 3. Testleri çalıştır
mvn clean test

# Ortam belirterek çalıştır
mvn clean test -DENV=qa
mvn clean test -DENV=staging
mvn clean test -DENV=prod

# Tag ile filtreleme
mvn clean test -Dcucumber.filter.tags="@Hepsiburada"
```

### Paralel Çalıştırma

```bash
# 2 thread ile paralel
mvn clean test -Dparallel.thread.count=2
```

> **Not:** Paralel çalıştırma için her thread'e ayrı emülatör ve Appium sunucusu gerekir.

## Raporlama

```bash
# Allure raporu oluştur ve tarayıcıda aç
mvn allure:serve

# Cucumber HTML raporu
# target/cucumber-reports/cucumber.html
```

## Proje Yapısı

```
src/
├── main/java/com/hepsiburada/
│   ├── base/BasePage.java           # Tüm sayfa nesnelerinin temel sınıfı
│   ├── config/ConfigReader.java     # Ortam bazlı konfigürasyon
│   ├── driver/DriverFactory.java    # Thread-safe Appium driver yönetimi
│   ├── hooks/CucumberHooks.java     # Test yaşam döngüsü yönetimi
│   └── utils/                       # Yardımcı sınıflar (Wait, Screenshot, Server)
├── main/resources/
│   ├── config.properties            # Varsayılan ayarlar
│   ├── config-qa.properties         # QA ortamı
│   ├── config-staging.properties    # Staging ortamı
│   ├── config-prod.properties       # Production ortamı
│   └── logback.xml                  # Log ayarları
└── test/
    ├── java/com/hepsiburada/
    │   ├── pages/HomePage.java      # Sayfa nesnesi (Page Object)
    │   ├── runners/TestRunner.java   # Test çalıştırıcı
    │   └── stepdefinitions/         # Cucumber adım tanımları
    └── resources/
        ├── features/                # BDD senaryo dosyaları
        └── testng.xml               # TestNG suite ayarları
```

## Konfigürasyon

Ayarlar `src/main/resources/config.properties` dosyasından okunur. Ortam bazlı dosyalar (`config-qa.properties` vb.) varsayılan değerleri geçersiz kılar.

Komut satırından da geçersiz kılınabilir:

```bash
mvn clean test -Dandroid.udid=emulator-5556 -Dappium.url=http://192.168.1.100:4723
```

## CI/CD — GitHub Actions

`.github/workflows/mobile-tests.yml` dosyası oluşturun:

```yaml
name: Mobil Testler

on:
  push:
    branches: [ main ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v4

      - uses: actions/setup-java@v4
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Appium Kurulumu
        run: |
          npm install -g appium
          appium driver install uiautomator2

      - name: Testleri Çalıştır
        uses: reactivecircus/android-emulator-runner@v2
        with:
          api-level: 34
          script: |
            appium &
            sleep 5
            mvn clean test -DENV=qa

      - name: Allure Raporu
        if: always()
        uses: actions/upload-artifact@v4
        with:
          name: allure-results
          path: target/allure-results/
```
