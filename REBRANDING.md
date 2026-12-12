# NaBeat — Catatan Rebranding

Fork dari [Sonara](https://github.com/Arkrega/Sonara) 2.1.1 (GPL-3.0).
Dokumen ini mencatat **semua** yang diubah dari upstream.

---

## 1. Identitas

| Item | Sonara | NaBeat |
|---|---|---|
| Nama aplikasi | `SONARA` | `NaBeat` |
| applicationId | `com.arkrega.sonara` | `id.nabeat.music` |
| Kotlin package | `com.sonara.music` | `id.nabeat.music.music` |
| Gradle namespace | `com.sonara.music` | `id.nabeat.music.music` |
| rootProject | `Sonara` | `NaBeat` |
| Versi | 2.1.1 (20) | 1.0.0 (1) |
| Crate Rust | `sonara-core` / `sonara_core` | `nabeat-core` / `nabeat_core` |

Sumber tunggal branding: **`rega.properties`**.

> Catatan: `namespace` jadi `id.nabeat.music.music` karena modul `app` memakai
> akhiran `.music`. Ini konsisten dengan struktur folder
> `app/src/main/kotlin/id/nabeat/music/music/`. Kalau ingin lebih rapi
> (`id.nabeat.music` saja), perlu rename package Kotlin sekali lagi — belum
> dilakukan agar tidak memperbesar risiko.

---

## 2. Yang di-rename massal

- **479 file Kotlin** dipindah ke `id/nabeat/music/music/`
- Semua identifier `Sonara*` → `NaBeat*` (mis. `SonaraTheme` → `NaBeatTheme`,
  `SonaraSwitch` → `NaBeatSwitch`, `SonaraNativeCore` → `NaBeatNativeCore`)
- 3 file sumber di-rename: `SonaraDesign.kt`, `SonaraWidgetManager.kt`,
  `SonaraNativeCore.kt`
- 53 file `sonara_strings.xml` → `nabeat_strings.xml` (nama key resource
  **tidak** diubah, hanya isi teks — supaya tidak ada referensi kode yang patah)
- Teks nama aplikasi di 40+ locale → `NaBeat`
- Style tema: `Theme.Sonara` → `Theme.NaBeat`, `SonaraPlaylistWidget*` → `NaBeatPlaylistWidget*`
- Direktori export: `Documents/SonaraExports/` → `Documents/NaBeatExports/`

---

## 3. Tema warna baru

Diambil dari logo NaBeat: crimson `#E00040` + violet `#6000D0`.

**File:** `app/src/main/kotlin/id/nabeat/music/music/ui/theme/Theme.kt`

| Token | Lama (Sonara) | Baru (NaBeat) |
|---|---|---|
| background | `#08090A` | `#08060A` |
| surface | `#101113` | `#121016` |
| surfaceVariant | `#17181B` | `#1A1720` |
| primaryAccent | `#5E6AD2` (indigo) | `#E00040` (crimson) |
| primaryAccent (light) | `#5E6AD2` | `#C40039` |
| tertiary | `#4EA7FC` | `#8A4DFF` (violet) |
| DefaultThemeColor | `#5E6AD2` | `#E00040` |

Gradien `NaBeatGlowBrush` di `NaBeatDesign.kt` juga diganti dari
indigo/blue wash → crimson/violet.

**Dampak:** semua permukaan UI ikut berubah karena memakai token ini.
Warna album art tetap diambil dinamis oleh `PlayerColorExtractor`.

---

## 4. Ikon launcher

Digenerate dari `assets/nabeat-logo.png` (simbol waveform, tanpa wordmark):

- `mipmap-{mdpi..xxxhdpi}/ic_launcher.png` + `_round` + `_static`
- `drawable-nodpi/ic_launcher_foreground.png` (adaptive, 432×432)
- `drawable-nodpi/ic_launcher_monochrome.png` (tema monokrom Android 13+)
- `app/src/main/ic_launcher-playstore.png` (512×512)
- Background: `#08060A`

File `.webp` lama dihapus agar tidak bentrok dengan `.png` baru.

---

## 5. Fitur baru

### Sleep timer cepat di menu pemutar

**File baru:** `ui/menu/QuickSleepTimerDialog.kt`
**Diubah:** `ui/menu/PlayerMenu.kt`

Sebelumnya sleep timer hanya bisa diakses lewat Settings. Sekarang ada di menu
pemutar (tombol ⋮):

- Chip cepat: 15 / 30 / 60 menit
- Daftar: 10 / 20 / 45 / 90 menit
- **"End of current song"** — berhenti saat lagu ini habis
- **Custom** — 1–600 menit
- Kalau timer sedang jalan, muncul opsi **Cancel timer**

Memakai `SleepTimer` yang sudah ada di `playback/SleepTimer.kt` (tidak ada
perubahan pada engine timer).

---

## 6. Perbaikan penting (JNI)

Nama simbol JNI di Rust **wajib** mengikuti package + nama kelas Java/Kotlin.
Karena package dan kelas berubah, simbol di `nabeat-core/src/lib.rs` ikut
diubah:

```
Java_com_sonara_music_utils_SonaraNativeCore_* 
  → Java_id_nabeat_music_music_utils_NaBeatNativeCore_*
```

Kalau ini terlewat, `System.loadLibrary("nabeat_core")` akan berhasil tapi
semua `external fun` gagal dengan `UnsatisfiedLinkError` saat runtime.
Sudah diverifikasi: 10 simbol ↔ 10 method, cocok semua.

`app/proguard-rules.pro` juga diperbarui agar kelas native tidak di-obfuscate.

---

## 7. CI / Build

- `.github/workflows/android-ci.yml` — path Rust & nama artifact disesuaikan
- `.github/workflows/stable-release.yml` — idem, `NaBeat.apk`
- **`.github/workflows/build-apk.yml`** — workflow baru, bisa dipicu manual
  (pilih flavor `foss`/`gms`/`izzy`), upload APK sebagai artifact, dan
  otomatis menempel APK ke GitHub Release kalau di-tag `v*`

---

## 8. Yang sengaja TIDAK diubah

- Nama key resource (`sonara_*`, `listen_on_sonara`) — mengubahnya hanya
  menambah risiko tanpa manfaat terlihat
- `THIRD_PARTY_NOTICES` — atribusi GPL ke Sonara **wajib** dipertahankan
- `LICENSE` — tetap GPL-3.0
- Prefiks env var `SONARA_*` / `REGA_*` di build script — masih berfungsi,
  hanya nama internal

---

## 9. Lisensi

NaBeat adalah turunan Sonara. Sesuai **GPL-3.0**:

- Kode sumber NaBeat **harus** tetap dibuka dengan lisensi GPL-3.0
- Atribusi ke Sonara di `THIRD_PARTY_NOTICES` **tidak boleh** dihapus
- Jika didistribusikan, sumber harus tersedia

---

## 10. Status verifikasi

| Item | Status |
|---|---|
| Rename package & identifier | ✅ 0 sisa referensi lama |
| Tema & warna | ✅ |
| Ikon launcher | ✅ digenerate |
| Simbol JNI ↔ method Kotlin | ✅ 10/10 cocok |
| Kompilasi Kotlin (CI) | ✅ lolos |
| Build APK | ✅ sukses — 6.4 MB, `libnabeat_core.so` terpaket |
