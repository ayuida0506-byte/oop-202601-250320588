# Catatan Minggu 13: REST API Lanjutan dan Modern OOP

## Yang saya kerjakan
Menambah validasi Jakarta, global exception handler, laporan aset per jenis memakai stream, serta pembungkus generik `HasilHalaman<T>`.

## Keputusan desain
Kesalahan validasi memakai map per field; kesalahan domain memakai bentuk `KesalahanApi` dengan status dan pesan.

## Kendala
Tidak ada kegagalan pada 7 tes Minggu 13.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot menggunakan Copilot SDK di VS Code.
- Bagian yang dibantu AI: Validasi request, handler exception, grouping stream, dan dokumentasi catatan.
- Prompt utama: "Lengkapi REST API lanjutan dan modern OOP sesuai Minggu 13."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Belum ada penolakan yang tercatat; perlu pengujian ulang untuk skenario jarang.
- Satu hal yang saya pahami lebih baik sekarang: Bentuk error API yang seragam memudahkan klien menerima respons 400, 404, dan 409.
