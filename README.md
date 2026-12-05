# ArtDroid PC Launcher (v1.0.0)

**ArtDroid Launcher** (`com.alfadesk.artdroid`) adalah launcher Android Native Java bergaya **Windows 11**, terinspirasi dari HyperDroid dan dikembangkan oleh **ArtProject · AlfaDesk Team**.

Source code Android lengkap berada di direktori [`ArtDroid/`](./ArtDroid), dan build APK otomatis berjalan melalui [`.github/workflows/android-build.yml`](./.github/workflows/android-build.yml).

---

## Ringkasan Proyek

- **App Name:** ArtDroid Launcher
- **Package Name:** `com.alfadesk.artdroid`
- **Developer:** ArtProject · AlfaDesk Team
- **Version:** `1.0.0`
- **Language:** Java (Android Native XML)
- **Compatibility:** Android 5.0 Lollipop (API 21) – Android 15 (API 35)
- **Dukungan Perangkat:** Smartphone, Tablet, Landscape, RAM rendah, Touchscreen, Mouse & Keyboard Bluetooth

---

## Build APK di GitHub Actions

1. Push ke branch `main` atau jalankan workflow **ArtDroid Android APK Build** secara manual di tab **Actions** (`workflow_dispatch`).
2. Setelah workflow selesai, buka run terbaru dan unduh artifact **ArtDroid-Debug-APK**.
3. Untuk build **Release APK**, tambahkan GitHub Secrets (`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`) lalu push tag rilis (contoh: `v1.0.0`).

Dokumentasi lengkap instalasi dan struktur file tersedia di [`ArtDroid/README.md`](./ArtDroid/README.md).
