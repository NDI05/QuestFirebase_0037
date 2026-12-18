# QuestFirebase_0037

Aplikasi **Data Firebase** untuk Activity 11 – Firebase, PAM Pertemuan 14. Aplikasi Android ini menggunakan Jetpack Compose dan koleksi `siswa` di Cloud Firestore untuk menampilkan, menambah, mengedit, dan menghapus data siswa.

## Menjalankan aplikasi

1. Buka repositori di Android Studio dan sinkronkan Gradle. Proyek dikompilasi dengan SDK 37 dan dapat dijalankan pada emulator atau perangkat dengan API 36 ke atas.
2. Gunakan konfigurasi Firebase pada `app/google-services.json`. Pastikan proyek Firebase memiliki database Cloud Firestore dan aplikasi memiliki akses ke koleksi `siswa` melalui aturan yang berlaku.
3. Jalankan modul `app` di emulator atau perangkat. Untuk memeriksa build dan tes unit dari terminal, jalankan `./gradlew :app:assembleDebug :app:testDebugUnitTest` dengan JDK Android Studio.

## Hasil running dan operasi

Screenshot diambil pada emulator Android API 36 dengan data contoh di Firestore Emulator. Operasi berhasil melalui antarmuka aplikasi.

| Operasi | Screenshot |
| --- | --- |
| Daftar awal | <img src="docs/bukti-pam14/01-daftar-awal.png" width="260" alt="Daftar sebelum penambahan siswa"> |
| Isi formulir tambah | <img src="docs/bukti-pam14/02-tambah.png" width="260" alt="Formulir tambah siswa yang telah diisi"> |
| Daftar setelah tambah | <img src="docs/bukti-pam14/03-daftar-setelah-tambah.png" width="260" alt="Siswa contoh muncul di daftar"> |
| Baca detail | <img src="docs/bukti-pam14/04-detail.png" width="260" alt="Detail nama, alamat, dan telepon siswa"> |
| Edit alamat | <img src="docs/bukti-pam14/05-edit.png" width="260" alt="Formulir edit dengan alamat Bantul"> |
| Detail setelah edit | <img src="docs/bukti-pam14/06-detail-setelah-edit.png" width="260" alt="Detail menampilkan alamat Bantul setelah disimpan"> |
| Konfirmasi hapus | <img src="docs/bukti-pam14/07-konfirmasi-hapus.png" width="260" alt="Dialog konfirmasi hapus siswa"> |
| Daftar setelah hapus | <img src="docs/bukti-pam14/08-daftar-setelah-hapus.png" width="260" alt="Daftar kembali kosong setelah siswa dihapus"> |

## Pencocokan lampiran MyKlass

| Gambar | Penerapan di proyek |
| --- | --- |
| `AndroidManifest.png` | Mendaftarkan `AplikasiDataSiswa` serta izin Internet dan status jaringan. |
| `ContainerApp.kt.png` | Menyediakan satu repository Firestore secara lazy lewat kontainer aplikasi. |
| `DestinasiDetail.kt.png` | Rute `detail_siswa/{idSiswa}` dan judul Detail Siswa. |
| `DestinasiEdit.kt.png` | Rute `item_edit/{idSiswa}` dan judul Edit Siswa. |
| `DestinasiEntry.kt.png` | Rute `item_entry` dan judul Tambah Siswa. |
| `DestinasiHome.kt.png` | Rute awal `home` dengan judul dari `app_name`. |
| `DestinasiNavigasi.kt.png` | Kontrak rute dan resource judul tiap tujuan. |
| `dimens.xml.png` | Resource spasi 8, 16, 20, dan 32 dp. |
| `EntryViewModel.kt.png` | Memvalidasi nama, alamat, dan telepon sebelum menyimpan. |
| `HalamanEntry.kt.png` | Formulir tiga kolom dengan tombol Submit yang mengikuti validasi. |
| `HalamanHome.kt.png` | Daftar kartu siswa, aksi tambah, serta tampilan memuat, kosong, dan gagal dengan Retry. Indikator memuat menggunakan komponen Material. |
| `HomeViewModel.kt.png` | Status Loading, Success, dan Error untuk pembacaan daftar. |
| `MainActivity.kt.png` | Memulai `DataSiswaApp` dengan tema Compose proyek. |
| `PenyediaViewModel.kt.png` | Membuat ViewModel melalui factory yang mengambil repository dari kontainer aplikasi. |
| `PetaNavigasi.kt.png` | Menghubungkan Home dan Entry, lalu melengkapi rute Detail dan Edit dari gambar struktur. |
| `ReposiitorySiswa.kt.png` | Memakai koleksi `siswa` dan bidang `id`, `nama`, `alamat`, serta `telpon`. Repo juga menangani detail, pembaruan, dan penghapusan. |
| `Siswa.kt.png` | Model, detail formulir, status validasi, dan fungsi konversi. ID tetap `Long` hingga navigasi. |
| `SiswaTopAppBar.kt.png` | Bilah judul terpusat dengan panah kembali di halaman selain Home. |
| `strings.xml.png` | Resource untuk judul, label formulir, status, dan dialog hapus. |
| `Susunan Project.png` | Paket `modeldata`, `repositori`, `ui.theme`, `view.controllNavigasi`, dan `view.route`. |
| `Susunan Project Part 2.png` | Halaman Home, Entry, Detail, dan Edit beserta ViewModel dan factory di paket `view`. |
