# Laporan Minggu 14

1. **Tujuan dan ruang lingkup**: Mengintegrasikan lapisan REST, service, repository/DAO, PostgreSQL, dan Docker.
2. **Desain**: Controller hanya memvalidasi dan memanggil service; service memakai repository/DAO; JDBC tetap terpusat pada kelas DAO.
3. **Hasil**: Tes Minggu 12–13 hijau; build Maven lokal berhasil. Tes database dan Docker membutuhkan konfigurasi `.env` serta Docker Desktop.
4. **Keputusan dan asumsi**: Keputusan aturan ambigu dicatat di `docs/asumsi.md`, terutama status aktif kuota dan batas interval.
5. **Kendala dan solusi**:
   - JDK terminal awal adalah JDK 8, sehingga build memakai JDK 27 lokal yang tersedia.
   - Database/PostgreSQL belum dikonfigurasi, sehingga tes Minggu 11 dilewati.
   - Docker Desktop belum dipastikan aktif, sehingga startup Docker ditandai manual.
6. **Refleksi**: Profil Spring memisahkan repository memori dan JDBC membantu pengujian REST tanpa bergantung pada database.
