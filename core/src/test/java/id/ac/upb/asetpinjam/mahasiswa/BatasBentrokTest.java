package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import id.ac.upb.asetpinjam.TestSupport;
import org.junit.jupiter.api.Test;

/**
 * FOLDER INI MILIK ANDA. Tulis tes Anda sendiri di sini (minggu 7 dan seterusnya).
 *
 * <p>Tes dosen sengaja tidak menentukan: apakah peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama
 * bentrok? Putuskan, catat alasannya di docs/asumsi.md, lalu tuliskan tesnya di sini.
 * Hapus @Disabled setelah Anda mengisinya.
 *
 * <p>Syarat minggu 10: folder ini memuat minimal 8 tes (tidak termasuk contoh bawaan ini).
 */
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman pertama = TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 11);
        Peminjaman kedua = TestSupport.pinjam(
                "P-2", new Peminjam("M-2", "Mahasiswa 2"), TestSupport.ruang("R-1"), 11, 13);

        jadwal.tambah(pertama);

        assertThat(jadwal.bentrok(kedua)).isFalse();
    }

    @Test
    void intervalTumpangTindihDianggapBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman lama = TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 12);
        Peminjaman baru = TestSupport.pinjam(
                "P-2", new Peminjam("M-2", "Mahasiswa 2"), TestSupport.ruang("R-1"), 11, 13);
        jadwal.tambah(lama);
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void asetBerbedaTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 12));
        Peminjaman lain = TestSupport.pinjam(
                "P-2", new Peminjam("M-2", "Mahasiswa 2"), TestSupport.ruang("R-2"), 10, 11);
        assertThat(jadwal.bentrok(lain)).isFalse();
    }

    @Test
    void dendaNegatifDitolak() {
        assertThatThrownBy(() -> TestSupport.ruang("R-1").hitungDenda(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void perpindahanDiajukanKeDisetujuiSah() {
        Peminjaman p = TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 10);
        p.ubahStatus(StatusPeminjaman.DISETUJUI);
        assertThat(p.getStatus()).isEqualTo(StatusPeminjaman.DISETUJUI);
    }

    @Test
    void statusDiajukanTidakDapatLangsungDipinjam() {
        Peminjaman p = TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 10);
        assertThatThrownBy(() -> p.ubahStatus(StatusPeminjaman.DIPINJAM))
                .isInstanceOf(RuntimeException.class);
        assertThat(p.getStatus()).isEqualTo(StatusPeminjaman.DIAJUKAN);
    }

    @Test
    void laptopTidakMengisiKuotaSaatDitolak() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman ditolak = TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.laptop("L-1"), 9, 10);
        ditolak.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(ditolak);
        Peminjaman lain = TestSupport.pinjam(
                "P-2", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.laptop("L-2"), 11, 12);
        assertThat(jadwal.bentrok(lain)).isFalse();
    }

    @Test
    void hapusPeminjamanMengembalikanTrueSekali() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 10));
        assertThat(jadwal.hapus("P-1")).isTrue();
        assertThat(jadwal.hapus("P-1")).isFalse();
    }

    @Test
    void daftarUrutMenurutWaktuMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        jadwal.tambah(TestSupport.pinjam(
                "P-2", new Peminjam("M-2", "Mahasiswa 2"), TestSupport.ruang("R-2"), 13, 14));
        jadwal.tambah(TestSupport.pinjam(
                "P-1", new Peminjam("M-1", "Mahasiswa 1"), TestSupport.ruang("R-1"), 9, 10));
        assertThat(jadwal.semuaUrutMulai()).extracting(Peminjaman::getId)
                .containsExactly("P-1", "P-2");
    }
}
