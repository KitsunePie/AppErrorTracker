# Uygulama Hata Takipçisi

[![GitHub license](https://img.shields.io/github/license/KitsunePie/AppErrorTracker?color=blue&style=flat-square)](https://github.com/KitsunePie/AppErrorTracker/blob/master/LICENSE)
[![GitHub CI](https://img.shields.io/github/actions/workflow/status/KitsunePie/AppErrorTracker/commit_ci.yml?label=CI%20builds&style=flat-square)](https://github.com/KitsunePie/AppErrorTracker/actions/workflows/commit_ci.yml)
[![GitHub release](https://img.shields.io/github/v/release/KitsunePie/AppErrorTracker?display_name=release&logo=github&color=green&style=flat-square)](https://github.com/KitsunePie/AppErrorTracker/releases)
![GitHub all releases](https://img.shields.io/github/downloads/KitsunePie/AppErrorTracker/total?label=downloads&style=flat-square)
![GitHub all releases](https://img.shields.io/github/downloads/Xposed-Modules-Repo/com.fankes.apperrorstracking/total?label=LSPosed%20downloads&labelColor=F48FB1&style=flat-square)

[![Telegram CI](https://img.shields.io/badge/CI%20builds-Telegram-blue.svg?logo=telegram&style=flat-square)](https://t.me/AppErrorTracker_CI)
[![Telegram Official Channel](https://img.shields.io/badge/official%20channel-Telegram-blue.svg?logo=telegram&style=flat-square)](https://t.me/AppErrorTracker)
[![Telegram Channel](https://img.shields.io/badge/channel-Telegram-blue.svg?logo=telegram&style=flat-square)](https://t.me/XiaofangDaily)
[![Telegram](https://img.shields.io/badge/discussion-Telegram-blue.svg?logo=telegram&style=flat-square)](https://t.me/XiaofangInternet)
[![QQ](https://img.shields.io/badge/discussion-QQ-blue.svg?logo=tencent-qq&logoColor=red&style=flat-square)](https://qm.qq.com/cgi-bin/qm/qr?k=dp2h5YhWiga9WWb_Oh7kSHmx01X8I8ii&jump_from=webapi&authKey=Za5CaFP0lk7+Zgsk2KpoBD7sSaYbeXbsDgFjiWelOeH4VSionpxFJ7V0qQBSqvFM)
[![QQ Channel](https://img.shields.io/badge/discussion-QQ%20频道-blue.svg?logo=tencent-qq&logoColor=red&style=flat-square)](https://pd.qq.com/s/44gcy28h)

<img src="img-src/icon.png" width = "100" height = "100" alt="LOGO"/>

[English](README.md) |
[Português (Brasil)](README-pt-BR.md) |
[Português (Portugal)](README-pt-PT.md) |
Türkçe |
[简体中文](README-zh-CN.md) |
[繁體中文 (香港)](README-zh-HK.md) |
[繁體中文 (澳門)](README-zh-MO.md) |
[繁體中文 (台灣)](README-zh-TW.md) |
[日本語](README-ja-JP.md)

Sistemdeki uygulama hatalarını takip edin.

## Bu nedir

Bu proje, Android geliştiricileri için tasarlanmış bir Android Xposed modülüdür.

Bir bilgisayara bağlanamadığınız ve ADB kullanamadığınız durumlarda, yüklü herhangi bir uygulamadan gelen istisnaları hızlıca yakalamak ve
sorunu hızla tespit etmek için bu modülü kullanabilirsiniz.

Çökme günlükleri geliştiriciler için çok değerlidir. Geliştirici olmasanız bile, geliştiricilerin sorunları hızla çözebilmesi için onlara daha
fazla istisna bilgisi sağlamak amacıyla bu modülü yükleyebilirsiniz.

Etkinleştirildiğinde Uygulama Hata Takipçisi sistem servislerine bağlanır. Varsayılan olarak, uygulama hatalarını sistemin yerel çökme işleme süreci
aracılığıyla yakalar ve uygulama yapılandırma şablonlarına göre uyarılar gösterir.

## Uyumluluk Notları

- **LSPosed** (kapsam: "Sistem Çerçevesi" / "System Framework") önerilir
- En düşük desteklenen sürüm: Android 7.0

### Ek Durumlar

Bir uygulama hataları `Thread.UncaughtExceptionHandler` veya **Bugly** gibi araçlarla yakalayıp sisteme iletmediğinde, modül bunları
varsayılan olarak yakalayamaz.

Android 8.0 ve üzerinde, bu kayıtları sistem günlükleriyle tamamlamak için "Bildirilmeyen hataları kaydet" seçeneğini (varsayılan olarak
kapalıdır) etkinleştirebilirsiniz:

- Ek kayıtlar yalnızca Hata Geçmişi'ne kaydedilir ve uyarı tetiklemez. Çökme arayüzünden uygulamanın kendisi sorumlu olmaya devam eder
- Aynı hata daha sonra sistemin çökme işleme sürecine girerse, kayıtlar otomatik olarak birleştirilir ve normal şablon tabanlı uyarılar devam eder

Sınırlamalar: Sistem günlükleme mekanizmaları nedeniyle bu özellik her sistemi kapsayamaz. Uygulama kodundaki sıradan `try-catch` bloklarıyla
yakalanan hatalar da kapsam dışındadır.

## Özellik Listesi

- [x] Sistemin uygulama çökme iletişim kutularını devralır
- [x] İletişim kutusu, bildirim ve kısa uyarı (Toast) dahil birden fazla hata bildirme yöntemi sunar
- [x] Farklı uygulama süreçlerinden gelen hataları görüntüler
- [x] "Hata Geçmişi" Hızlı Ayarlar kutucuğundan veya ana ekrandan erişilebilen hata geçmişini kaydeder
- [x] Benzer hataları sorun bazında gruplandırır
- [x] Uygulama yapılandırma şablonları ile her uygulama için ayrı bir hata uyarı yöntemi belirlemenizi sağlar
- [x] Hata raporlarını kopyalar, paylaşır ve dışa aktarır

## Sürüm Kanalları

| <img src="https://avatars.githubusercontent.com/in/15368?s=64&v=4" width = "30" height = "30" alt="LOGO"/> | [GitHub CI](https://github.com/KitsunePie/AppErrorTracker/actions/workflows/commit_ci.yml) | CI otomatik derlemeleri (beta) |
|------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------|--------------------------------|

| <img src="https://github.com/peter-iakovlev/Telegram/blob/public/Icon.png?raw=true" width = "30" height = "30" alt="LOGO"/> | [Telegram CI Kanalı](https://t.me/AppErrorTracker_CI) | CI otomatik derlemeleri (beta) |
|-----------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------|--------------------------------|

| <img src="https://avatars.githubusercontent.com/in/15368?s=64&v=4" width = "30" height = "30" alt="LOGO"/> | [GitHub Releases](https://github.com/KitsunePie/AppErrorTracker/releases) | Resmî sürümler (kararlı) |
|------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------|--------------------------|

| <img src="https://avatars.githubusercontent.com/u/78217009?s=200&v=4?raw=true" width = "30" height = "30" alt="LOGO"/> | [Xposed-Modules-Repo](https://github.com/Xposed-Modules-Repo/com.fankes.apperrorstracking/releases) | Resmî sürümler (kararlı) |
|------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------|--------------------------|

Bu modülün sürüm adresleri yalnızca yukarıda listelenenlerle sınırlıdır. Diğer resmî olmayan kanallardan indirilen sürümlerin yol açabileceği
etkilerden sorumlu değiliz.

### Senaryoya Göre Modül Sürümü Seçimi

Bu projenin kurulum paketleri iki kanalda sunulur: **modern** ve **legacy**.

- **modern** olarak işaretlenen sürümler, LSPosed gibi libxposed API'sini destekleyen Xposed çerçeveleri içindir
- **legacy** olarak işaretlenen sürümler, eski LSPosed (≤ 1.9.0), EdXposed vb. gibi Xposed Framework API'sini destekleyen Xposed çerçeveleri içindir

**modern** sürüm, LSPosed 2.1.0+ üzerinde otomatik sıcak yeniden yüklemeyi (hot reload) destekler. İlk kurulumdan sonra sonraki modül
güncellemeleri sistemi yeniden başlatmadan etkinleşir.

## Çeviri Katkısı

Bu projeyi kendi dilinize çevirmek için katkılarınızı memnuniyetle karşılıyoruz.

Bkz. [Çeviri Katkıda Bulunanlar](TRANSLATORS.md).

## Notlar

1. Bu yazılım ücretsizdir ve yalnızca öğrenme ile iletişim amacıyla, ilgi doğrultusunda geliştirilmiştir. Resmî olmayan bir kanaldan ücret
   ödeyerek edindiyseniz dolandırılmış olabilirsiniz; şüpheli durumları bize bildirmenizi rica ederiz.
2. Bu yazılım **GNU Affero General Public License (AGPL 3.0)** altında lisanslanmıştır. Lisans koşullarına göre:
    1. Tüm türev çalışmalar aynı AGPLv3 lisansını kullanmalıdır
    2. Bu yazılım veya değiştirilmiş sürümleri dağıtılırken eksiksiz kaynak kodu sağlanmalıdır
    3. Orijinal telif hakkı bildirimi ve lisans bilgileri korunmalıdır
    4. Başkalarının bu yazılımı özgürce kullanmasını kısıtlayacak ek sınırlamalar getirilemez
3. AGPLv3 koşulları altında özgür dağıtımı ve geliştirmeyi teşvik ediyoruz; ancak lütfen yazarın emeğine saygı gösterin ve orijinal yazarı taklit
   etmeyin.

## Daha Fazla Proje

<!--suppress HtmlDeprecatedAttribute -->
<div align="center">
    <h2>Hey, bir saniye! 👋</h2>
    <h3>Bu proje işinize yaradıysa aşağıdaki diğer çalışmalarıma da göz atmaya ne dersiniz?</h3>
    <h3>Size değer kattıysa takip etmekten veya yıldız ⭐️ bırakmaktan çekinmeyin!</h3>
    <h1><a href="https://github.com/fankes/fankes/blob/main/project-promote/README.md">→ Diğer projelerimi keşfetmek için buraya tıklayın ←</a></h1>
</div>

## Star History

[![Star History Chart](https://api.star-history.com/chart?repos=KitsunePie/AppErrorTracker&type=date&legend=top-left&sealed_token=A1gr7fqoVkb_cfNVAqsP2-cUkQQasPJzx02KPDXmBQl1Kf6xFlVSa-6eBAT3-O86mJu6AbujmsQIxFrfXJGDno59vwhHTzCx7mFvKSWswYZkFRhiSDUACg)](https://www.star-history.com/?repos=KitsunePie%2FAppErrorTracker&type=date&legend=top-left)

## Lisans

- [AGPL-3.0](https://www.gnu.org/licenses/agpl-3.0.html)

```
Copyright (C) 2017 Fankes Studio(qzmmcn@163.com)

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU Affero General Public License as
published by the Free Software Foundation, either version 3 of the
License, or (at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU Affero General Public License for more details.

You should have received a copy of the GNU Affero General Public License
along with this program.  If not, see <https://www.gnu.org/licenses/>.
```

Powered by [YukiHook](https://github.com/HighCapable/YukiHook)

Copyright © 2017 Fankes Studio(qzmmcn@163.com)