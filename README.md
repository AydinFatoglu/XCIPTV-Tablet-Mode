# XCIPTV Tablet UI Mode

XCIPTV'nin TV veya hibrit Android cihazlarda **tablet/normal arayüz modunda** açılmasını sağlayan, yalnızca `com.nathnetwork.xciptv` paketini etkileyen küçük bir LSPosed modülüdür.

## Neyi çözüyor?

Bazı hibrit Android cihazlarda hem TV hem dokunmatik ekran özellikleri bulunur. Sistem `UI_MODE_TYPE_TELEVISION` bildirdiğinde XCIPTV kendisini TV uygulaması gibi açar; arayüz kumandaya göre şekillenir ve dokunmatik kullanım bazı ekranlarda yetersiz kalabilir.

Bu modül, yalnız XCIPTV süreci içinde yapılan şu çağrının sonucunu değiştirir:

```java
UiModeManager.getCurrentModeType()
```

XCIPTV bu çağrıdan `UI_MODE_TYPE_NORMAL` sonucunu alır ve cihazı tablet/normal Android cihaz olarak değerlendirir. Cihazın genel TV modu, diğer uygulamalar ve sistem arayüzü değişmez.

## Özellikler

- Yalnızca `com.nathnetwork.xciptv` paketinde çalışır.
- XCIPTV APK'sını değiştirmez veya yeniden paketlemez.
- Uygulama verilerine ve kullanıcı ayarlarına dokunmaz.
- Cihazın genel `uiMode` değerini değiştirmez.
- Yeniden başlatmalardan sonra LSPosed üzerinden kalıcı çalışır.
- Modül devre dışı bırakıldığında davranış tamamen eski haline döner.

## Gereksinimler

- Root erişimi
- Çalışan bir LSPosed kurulumu (cihaza göre Zygisk veya Riru)
- XCIPTV (`com.nathnetwork.xciptv`)

> Bu proje XCIPTV'nin kendisini veya değiştirilmiş bir XCIPTV APK'sını içermez. Yalnızca çalışma anındaki Android API sonucunu uygulamaya özel olarak değiştirir.

## Kurulum

1. [Releases](https://github.com/AydinFatoglu/XCIPTV-Tablet-Mode/releases) bölümünden modül APK'sını indirin.
2. APK'yı normal bir Android uygulaması gibi kurun.
3. LSPosed Manager'ı açın ve **XCIPTV Tablet UI Mode** modülünü etkinleştirin.
4. Kapsam olarak yalnızca **XCIPTV (`com.nathnetwork.xciptv`)** paketini seçin.
5. XCIPTV'yi zorla durdurup yeniden açın. Gerekirse cihazı yeniden başlatın.

## Kaldırma

LSPosed Manager içinden modülü kapatın veya modül APK'sını kaldırın. Ardından XCIPTV'yi zorla durdurup yeniden açın. Uygulama tekrar cihazın gerçek TV modu sonucunu kullanır.

## Teknik çalışma şekli

Modül, XCIPTV süreci yüklenirken `UiModeManager.getCurrentModeType()` metodunu Xposed API ile hook eder ve dönüş değerini `Configuration.UI_MODE_TYPE_NORMAL` olarak ayarlar. Paket adı kontrolü ve LSPosed kapsamı birlikte kullanıldığı için hook başka süreçlerde uygulanmaz.

Ana hook kodu: [`XCIPTVTabletMode.java`](src/com/aydinfatoglu/xciptvtabletuimode/XCIPTVTabletMode.java)

## Test edilen ortam

- Android 11 / API 30
- 32-bit ARM kullanıcı alanı
- Magisk + Riru + LSPosed
- XCIPTV 7.0
- Sistem genel modu test sırasında TV (`UI_MODE_TYPE_TELEVISION`) olarak kalmıştır.

Farklı Android, LSPosed veya XCIPTV sürümlerinde davranış değişebilir.

## Güvenlik ve sorumluluk

Root ve LSPosed sistem seviyesinde değişikliklerdir. Kurulumdan önce cihazınızın geri yüklenebilir bir yedeğini bulundurun. Bu proje bağımsız bir topluluk aracıdır; XCIPTV veya LSPosed geliştiricileriyle bağlantılı değildir.

## Lisans

[MIT](LICENSE)
