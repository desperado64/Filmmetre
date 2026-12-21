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

`secrets.properties` git tarafından yok sayılır. Değerler derleme sırasında `BuildConfig` alanlarına aktarılır.
`ADMOB_*` alanları yalnızca `:ads` modülü etkinleştirildiğinde kullanılır; modül şu an `:app` bağlantılı değildir.
Alternatif olarak aynı isimlerle ortam değişkenleri kullanılabilir.

### 2. Firebase yapılandırması

Firebase konsolundan `google-services.json` dosyasını indirip `app/google-services.json` olarak koyun.
Bu dosya git tarafından yok sayılır; örnek yapı `app/google-services.json.example` dosyasındadır.

## Mimari

Proje feature modüllerine ayrılmıştır:

- `:app` — application shell, MainActivity, drawer/navigation, Settings/About/Rating, app DI ve manifest
- `:common` — ortak modeller, adapter'lar, ortak layout/string/drawable/dimens, glide/joda/util
- `:ads` — opsiyonel AdMob/consent altyapısı; şu an `:app` tarafından bağlanmıyor, APK'ya girmiyor
- `:imdb` — IMDb data/domain/presentation katmanları, IMDb layout/raw/xml kaynakları ve IMDb ServiceLocator
- `:tmdb` — TMDb data/domain/presentation katmanları, TMDb layout kaynakları ve TMDb ServiceLocator

Bağımlılık yönü: `:app -> :imdb, :tmdb, :common`; `:imdb -> :common`; `:tmdb -> :common`.

IMDb ve TMDb akışları katmanlı mimariyle (data / domain / presentation) çalışır:

- `domain/model`: IMDb ve TMDb film, oyuncu, kişi, filmografi, yorum ve görsel yardımcı modelleri
- `domain/repository`: `ImdbRepository` ve `TmdbRepository` soyutlamaları
- `domain/usecase`: film/detay/kişi/liste/arama getiren kullanım senaryoları
- `data/remote`: MyApiFilms ve TMDb DTO'ları, Retrofit servisleri ve istek üreticileri
- `data/mapper`: API DTO'larından domain modellerine dönüşüm
- `data/repository`: detay toplama (sınırlı eşzamanlılık), önbellek ve hata yönetimi
- `di`: basit manuel `ServiceLocator`
- `presentation`: Activity/Fragment/ViewModel katmanı (ViewModel'ler yalnızca use case çağırır)

Eski RxJava tabanlı ağ çağrıları kaldırılmış; hem IMDb hem TMDb akışları coroutines kullanır.

Not: MyApiFilms API'si `Top`, `Bottom` ve `Search` bölümleri için artık veri/izin vermediğinden bu girişler
uygulamada bilgilendirme mesajıyla pasifleştirilmiştir. `In Theaters` ve `Coming Soon` yanıtları yalnızca
film ID'leri döndürdüğü için detaylar `idIMDB` endpoint'iyle önbelleklenerek tamamlanır.

## Reklamlar

Uygulama şu an reklamsız yayınlanır. AdMob, consent (UMP) ve ilgili bağımlılıklar `:ads` modülünde tutulur;
`:app`, `:common`, `:imdb` ve `:tmdb` bu modüle bağımlı değildir, dolayısıyla reklam SDK'sı APK'ya girmez.
Reklam çağrı yerleri `// Ads disabled` notuyla yorumlanmıştır.

Reklamları tekrar açmak için:

1. `:app`, `:imdb`, `:tmdb` modüllerinin `build.gradle` dosyalarına `implementation project(':ads')` ekleyin
   (banner `RatingFragment` için `:app` yeterlidir; interstitial çağrısı olan feature modülleri için ilgili modül).
2. `secrets.properties` içine `ADMOB_*` değerlerini ekleyin.
3. `// Ads disabled` ile yorumlanmış import ve çağrıları geri açın.
4. `app/src/main/AndroidManifest.xml` içindeki reklam meta-data'larını geri getirmek için `:ads` manifestindeki
   `APPLICATION_ID` ve `DELAY_APP_MEASUREMENT_INIT` kayıtları modül bağımlılığıyla birleşir; `admobAppId`
   placeholder'ı `:ads/build.gradle` içinde tanımlıdır.
