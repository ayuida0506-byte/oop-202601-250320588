package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Minggu 11. Aturan sama dengan JdbcAsetDAO. Aset dimuat lewat AsetDAO yang diberikan,
 * peminjam dari tabel peminjam (join atau query terpisah, keputusan Anda).
 */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(Supplier<Connection> sumberKoneksi, AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman peminjaman) {
        try (Connection koneksi = sumberKoneksi.get()) {
            try (PreparedStatement peminjamSql = koneksi.prepareStatement(
                    "INSERT INTO peminjam (id, nama) VALUES (?, ?) "
                            + "ON CONFLICT (id) DO UPDATE SET nama = EXCLUDED.nama")) {
                peminjamSql.setString(1, peminjaman.getPeminjam().id());
                peminjamSql.setString(2, peminjaman.getPeminjam().nama());
                peminjamSql.executeUpdate();
            }
            String sql = "INSERT INTO peminjaman (id, peminjam_id, aset_kode, mulai, selesai, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement ps = koneksi.prepareStatement(sql)) {
                ps.setString(1, peminjaman.getId());
                ps.setString(2, peminjaman.getPeminjam().id());
                ps.setString(3, peminjaman.getAset().getKode());
                ps.setTimestamp(4, Timestamp.valueOf(peminjaman.getMulai()));
                ps.setTimestamp(5, Timestamp.valueOf(peminjaman.getSelesai()));
                ps.setString(6, peminjaman.getStatus().name());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan peminjaman " + peminjaman.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = """
                SELECT p.id, p.peminjam_id, p.aset_kode, p.mulai, p.selesai, p.status,
                       pm.nama AS peminjam_nama
                FROM peminjaman p
                JOIN peminjam pm ON pm.id = p.peminjam_id
                WHERE p.id = ?
                """;
        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                String asetKode = rs.getString("aset_kode");
                var aset = asetDao.cariByKode(asetKode)
                        .orElseThrow(() -> new DataAksesException(
                                "Aset peminjaman tidak ditemukan: " + asetKode, null));
                Peminjam peminjam = new Peminjam(
                        rs.getString("peminjam_id"), rs.getString("peminjam_nama"));
                Peminjaman peminjaman = new Peminjaman(
                        rs.getString("id"),
                        peminjam,
                        aset,
                        rs.getTimestamp("mulai").toLocalDateTime(),
                        rs.getTimestamp("selesai").toLocalDateTime());
                peminjaman.setStatusDariPenyimpanan(
                        StatusPeminjaman.valueOf(rs.getString("status")));
                return Optional.of(peminjaman);
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari peminjaman " + id, e);
        }
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        String sql = "UPDATE peminjaman SET status = ? WHERE id = ?";
        try (Connection koneksi = sumberKoneksi.get();
             PreparedStatement ps = koneksi.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setString(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui status peminjaman " + id, e);
        }
    }
}
