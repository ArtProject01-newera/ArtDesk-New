# ArtDroid PC Launcher (v1.0.0)

**ArtDroid Launcher** (`com.alfadesk.artdroid`) adalah aplikasi **Android Native Java PC Desktop Launcher** bergaya **Windows 11**, terinspirasi dari HyperDroid dan dikembangkan oleh **ArtProject · AlfaDesk Team**.

---

## Ringkasan & Identitas

- **App Name:** ArtDroid Launcher
- **Package Name:** `com.alfadesk.artdroid`
- **Developer:** ArtProject · AlfaDesk Team
- **Version:** `1.0.0`
- **Language:** Java (Android Native XML)
- **Compatibility:** Android 5.0 Lollipop (API 21) – Android 15 (API 35)
- **Form Factors:** Smartphone, Tablet, Landscape, RAM rendah, Touchscreen, Mouse & Keyboard Bluetooth

---

## Fitur Utama

1. **Desktop Gaya Windows 11 & Multi-Workspace**
   - Wallpaper preset (Bloom, Midnight, Sunrise, Emerald) dan gambar kustom dari galeri.
   - Grid desktop dengan Drag & Drop ikon, Folder, Pintasan Aplikasi, Pintasan Website, dan Widget System Monitor (Jam, RAM, Penyimpanan, Baterai).
   - Klik kanan mouse atau tekan lama untuk Context Menu Desktop & Shortcut (Folder Baru, Dokumen Teks, Paste Shortcut, Rename, Ganti Ikon, Hapus, App Info, Uninstall).
   - Multi-Desktop Virtual Workspaces (`Desktop 1`, `Desktop 2`, `+ New Desktop`).

2. **Taskbar & System Tray**
   - Tombol Start Windows 11, Search cepat, pengalih Virtual Desktop, Pinned Apps, dan indikator jendela berjalan.
   - System Tray: Riwayat Clipboard, indikator Wi-Fi, indikator Baterai + status pengisian daya, Jam & Tanggal, Quick Settings, dan Notification Center.

3. **Start Menu & Manajemen Aplikasi**
   - Profil pengguna, Pencarian Aplikasi/File/Web, Pinned Apps, Recommended & Recent Files, All Apps Drawer alfabetis, pintasan Settings, dan Power Menu.
   - Deteksi aplikasi terpasang secara asinkron dengan `IconCache` hemat RAM.

4. **Floating Window Manager & Built-in Apps**
   - Jendela melayang multi-window: Pindah (drag titlebar), Ubah ukuran (resize grip), Minimize, Maximize/Restore, Snap Left, Snap Right, dan `Alt+Tab` Window Switcher.
   - **Aplikasi Bawaan:** File Manager (Internal, Downloads, Documents, Pictures, Music, Videos, APK, SAF Folder Picker), WebView Browser Multi-Tab (Google, YouTube, Gmail, Drive, Desktop Mode, Bookmarks, History, Downloads), Calculator, Notes, Calendar, Clock (Clock/Stopwatch/Timer), Photos, Music Player, Video Player, PDF Viewer (`PdfRenderer`), Text Editor, dan Settings.

5. **Dukungan Keyboard & Mouse Bluetooth**
   - Klik kanan (`BUTTON_SECONDARY`), scroll, drag & drop.
   - Pintasan keyboard: `Windows/Meta` (Start Menu), `Alt+Tab` (Window Switcher), `Ctrl+C` / `Ctrl+V` (Copy/Paste shortcut), `Ctrl+Space` (Search), `Ctrl+Arrow` (Pindah Desktop), `Esc` (Tutup overlay), `Enter` (Buka item terpilih).

---

## Persyaratan Build

- JDK 17 (Temurin / OpenJDK)
- Android SDK Platform 35 & Build Tools
- Gradle Wrapper (`./gradlew` sudah disertakan)

---

## Cara Upload ke GitHub

```bash
cd ArtDroid
git init
git add .
git commit -m "Initial release ArtDroid PC Launcher v1.0.0"
git branch -M main
git remote add origin https://github.com/<username>/ArtDroid.git
git push -u origin main
```

---

## Cara Build APK Menggunakan GitHub Actions

1. Setelah melakukan `push` ke branch `main`, buka tab **Actions** di repository GitHub Anda.
2. Workflow **ArtDroid Android APK Build** (`.github/workflows/android-build.yml`) akan berjalan otomatis, atau jalankan manual lewat tombol **Run workflow** (`workflow_dispatch`).
3. Untuk build **Release APK bertanda tangan**, tambahkan GitHub Repository Secrets berikut (jangan pernah commit file `.keystore` ke Git):
   - `KEYSTORE_BASE64`: Isi keystore dalam format base64
   - `KEYSTORE_PASSWORD`: Password keystore
   - `KEY_ALIAS`: Alias kunci
   - `KEY_PASSWORD`: Password kunci
4. Untuk membuat **GitHub Release** otomatis dengan lampiran APK (`v1.0.0`):
   ```bash
   git tag v1.0.0
   git push origin v1.0.0
   ```

---

## Cara Download & Instalasi APK

1. Buka tab **Actions** → pilih run terbaru **ArtDroid Android APK Build** → unduh artifact **ArtDroid-Debug-APK** (atau **ArtDroid-Release-APK** / halaman **Releases** untuk tag `v1.0.0`).
2. Ekstrak file `.zip` hasil unduhan untuk mendapatkan `app-debug.apk`.
3. Salin ke perangkat Android, aktifkan *Install from Unknown Sources*, lalu instal APK.

---

## Cara Menjadikan ArtDroid Sebagai Default Launcher

1. Tekan tombol **Home** pada perangkat Android setelah instalasi, lalu pilih **ArtDroid Launcher** → **Always**.
2. Atau buka **ArtDroid Settings** → tekan **Set as Default Launcher** → pilih **ArtDroid Launcher** di pengaturan Home default Android.

---

## Pengembang

**ArtProject · AlfaDesk Team**  
License: Apache-2.0
