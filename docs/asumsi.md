# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

## A-01: batas waktu bentrok
- Pertanyaan: Apakah peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok?
- Keputusan: Tidak bentrok; rentang diperlakukan sebagai interval setengah terbuka `[mulai, selesai)`.
- Alasan: Waktu selesai satu peminjaman dapat menjadi waktu mulai peminjaman berikutnya tanpa dua pemakaian aset yang bersamaan.
- Dampak ke kode: `JadwalPeminjaman.bentrok(Peminjaman)` hanya mengembalikan true saat interval benar-benar beririsan.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulai` seharusnya dibuat, tetapi tetap tidak diubah sesuai larangan eksplisit tidak mengubah file tes.

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

## A-08: Rumus denda progresif
- Pertanyaan: Bagaimana menghitung DendaProgresif tanpa melanggar aturan tidak turun dan selalu paling tidak sama dengan flat?
- Keputusan: `progresif = flat + (flat * hariTerlambat / 30)` untuk hari 1 sampai 30.
- Alasan: Rumus linear menentukan nilai hari ke-30 sebesar dua kali flat dan tetap tidak turun saat hari bertambah; pembulatan integer menjaga hasil rupiah.
- Dampak ke kode: `DendaProgresif.hitung(Aset, int)` dan validasi hari diwarisi dari `aset.hitungDenda(hari)`.
- Tes yang membuktikan: `Minggu05AbstraksiTest.dendaProgresifMemenuhiSyaratMinimal`.

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## A-09: Batas waktu hitungan denda
- Pertanyaan: Bagaimana denda dihitung bila terlambat kurang dari satu hari atau 25 jam?
- Keputusan: Sistem membulatkan ke bawah dan memakai jumlah hari bulat dari parameter API/domain.
- Alasan: Model denda saat ini menerima hari sebagai integer dan tidak memiliki satuan jam.
- Dampak ke kode: `Aset.hitungDenda(int hariTerlambat)` dan implementasi `AturanDenda`.
- Tes yang membuktikan: tes Minggu 5 dan 10; verifikasi manual diperlukan untuk deskripsi 25 jam.

## A-10: Pemakaian aset yang sama pada hari yang sama
- Pertanyaan: Bolehkah satu peminjam meminjam aset yang sama dua kali pada hari yang sama?
- Keputusan: Boleh jika rentang waktunya tidak beririsan, karena aturan bentrok tetap berorientasi interval.
- Alasan: Satu aset dapat dipakai berurutan tanpa bentrok pada batas waktu.
- Dampak ke kode: `JadwalPeminjaman.bentrok(Peminjaman)`.
- Tes yang membuktikan: `BatasBentrokTest` (perlu ditulis manual oleh pemilik repo sesuai larangan perubahan tes).

## A-11: Kerusakan aset saat pengembalian
- Pertanyaan: Siapa menanggung biaya bila kondisi aset memburuk tanpa saksi?
- Keputusan: Proses berisi status `DIPINJAM` sampai petugas mencatat kondisi; bukti saksi belum ditangani.
- Alasan: Sistem hanya mencatat status/kondisi aset dan belum memiliki data klaim.
- Dampak ke kode: `Aset.setKondisi` dan status peminjaman.
- Tes yang membuktikan: perlu skenario manual pada Minggu 14.

## A-12: Aset rusak sebelum serah terima
- Pertanyaan: Apa yang terjadi pada pengajuan yang disetujui bila aset rusak sebelum serah terima?
- Keputusan: Persetujuan dibatalkan/dikembalikan ke alur petugas dengan perubahan status aset sebelum `PINJAM`.
- Alasan: Tidak ada alur domain khusus yang memblokir aset rusak di ujung ini.
- Dampak ke kode: `Aset.bisaDipinjam()` harus diperiksa saat perubahan status menjadi `DIPINJAM`.
- Tes yang membuktikan: perlu tes buatan manual.

## A-13: Pembatalan mendadak
- Pertanyaan: Apakah pembatalan mendadak dikenai sanksi dan bolehkah DIAJUKAN langsung dibatalkan?
- Keputusan: Tidak ada sanksi otomatis; DIAJUKAN tidak berada pada jalur pembatalan menurut aturan pasti.
- Alasan: Dokumen hanya menetapkan pembatalan dari DISETUJUI.
- Dampak ke kode: `Peminjaman.ubahStatus`.
- Tes yang membuktikan: `Minggu09ExceptionTest`.

## A-14: Status yang menempati jadwal dan kuota
- Pertanyaan: Apakah DITOLAK/DIBATALKAN menempati jadwal dan apakah DIAJUKAN dihitung dalam kuota?
- Keputusan: DITOLAK/DIBATALKAN tidak menempati jadwal; hanya DISETUJUI/DIPINJAM dihitung dalam kuota laptop.
- Alasan: Mengikuti aturan pasti Minggu 9 dan menghindari blokir oleh peminjaman tidak aktif.
- Dampak ke kode: `JadwalPeminjaman.ajukan` dan status kuota.
- Tes yang membuktikan: `Minggu09ExceptionTest`.
