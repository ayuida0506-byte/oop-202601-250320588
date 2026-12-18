# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Mengimplementasikan controller aset, service aset, mapping request ke factory, dan respons HTTP untuk tambah, daftar, cari, serta hapus.

## Keputusan desain
Logic HTTP dipertahankan tipis di controller; pembuatan objek dilakukan oleh `AsetService` melalui `AsetFactory`.

## Kendala
Tidak ada kendala teknis pada tes Minggu 12.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot menggunakan Copilot SDK di VS Code.
- Bagian yang dibantu AI: Implementasi controller/service/repository dan pemetaan status HTTP.
- Prompt utama: "Kerjakan Minggu 12 sampai Minggu 15 secara berurutan sesuai aturan pasti."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Implementasi mengikuti kontrak tes; tidak ada penolakan desain yang tercatat.
- Satu hal yang saya pahami lebih baik sekarang: Controller sebaiknya hanya menghubungkan HTTP ke service dan tidak membuat objek aset sendiri.
