# Catatan Minggu 11: Persistensi Data DAO dan JDBC

## Yang saya kerjakan
Implementasi DAO aset dan peminjaman, pemetaan hierarki aset melalui `AsetFactory`, serta penanganan SQL dengan `PreparedStatement`, try-with-resources, dan `DataAksesException`.

## Keputusan desain
Hierarki aset dipetakan ke satu tabel `aset` menggunakan kolom jenis dan kolom khusus per jenis. Peminjam disimpan atau diperbarui sebelum peminjaman disimpan.

## Kendala
Tes database Minggu 11 dilewati karena variabel `DB_URL`, `DB_USER`, dan `DB_PASSWORD` tidak tersedia pada sesi ini dan Docker database tidak dijalankan.

## Penggunaan AI
- Alat yang dipakai: GitHub Copilot menggunakan Copilot SDK di VS Code.
- Bagian yang dibantu AI: Implementasi pola DAO/JDBC, mapping baris database ke model, dan catatan mingguan.
- Prompt utama: "Kerjakan Minggu 11 sampai Minggu 15 sesuai dokumen mingguan dan kebijakan AI."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Belum ada perubahan atau penolakan tambahan yang saya lakukan; hasil kode perlu diperiksa dan diuji dengan database lokal.
- Satu hal yang saya pahami lebih baik sekarang: Pemisahan SQL di DAO dan penggunaan factory membantu lapisan data membentuk kembali objek domain yang benar.
