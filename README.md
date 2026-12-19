# Filmmetre

## Kurulum

### 1. Gizli ayarlar

Proje kökünde `secrets.properties.example` dosyasını `secrets.properties` olarak kopyalayın ve gerçek değerleri girin:

```properties
TMDB_API_KEY=...
IMDB_API_KEY=...
ADMOB_APP_ID=ca-app-pub-xxxxxxxxxxxxxxxx~yyyyyyyyyy
ADMOB_INTERSTITIAL_ID=ca-app-pub-xxxxxxxxxxxxxxxx/yyyyyyyyyy
ADMOB_BANNER_ID=ca-app-pub-xxxxxxxxxxxxxxxx/yyyyyyyyyy
ADMOB_TEST_DEVICE_ID=...
```

`secrets.properties` git tarafından yok sayılır. Değerler derleme sırasında `BuildConfig` alanlarına ve
AdMob uygulama kimliği için manifest placeholder'ına (`admobAppId`) aktarılır.
Alternatif olarak aynı isimlerle ortam değişkenleri kullanılabilir.

### 2. Firebase yapılandırması

Firebase konsolundan `google-services.json` dosyasını indirip `app/google-services.json` olarak koyun.
Bu dosya git tarafından yok sayılır; örnek yapı `app/google-services.json.example` dosyasındadır.
