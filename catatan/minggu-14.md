# Catatan Minggu 14: Integrasi Individu

## Yang saya kerjakan
Menambah repository JDBC berbasis profil Spring, endpoint siklus peminjaman, dokumentasi Docker, diagram UML, asumsi tambahan, dan laporan singkat integrasi.

## Keputusan desain
Profil `!jdbc` memakai repository memori untuk pengujian API; profil `jdbc` mengganti aset dan peminjaman dengan implementasi PostgreSQL.

## Kendala
Docker/PostgreSQL belum dijalankan dalam sesi ini. Startup sistem dari Docker dan tes database perlu dilakukan manual.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot menggunakan Copilot SDK di VS Code.
- Bagian yang dibantu AI: Integrasi repository JDBC, endpoint peminjaman, Docker Compose, dokumentasi, dan catatan.
- Prompt utama: "Lengkapi Minggu 14 dan Minggu 15 tanpa mengubah pom, Java, dependency, atau file tes."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak mengubah file tes dan tidak membuat kredensial nyata; konfigurasi database diserahkan manual.
- Satu hal yang saya pahami lebih baik sekarang: Pemisahan profil memori/JDBC dapat menjaga tes REST independen dari kebutuhan database.
