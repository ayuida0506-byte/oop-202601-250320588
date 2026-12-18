package id.ac.upb.asetpinjam.api.peminjaman;

import id.ac.upb.asetpinjam.dao.JdbcAsetDAO;
import id.ac.upb.asetpinjam.dao.JdbcPeminjamanDAO;
import id.ac.upb.asetpinjam.dao.Koneksi;
import id.ac.upb.asetpinjam.dao.PeminjamanDAO;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.util.Optional;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

/** Implementasi PostgreSQL untuk PeminjamanDAO pada profil jdbc. */
@Repository
@Profile("jdbc")
public class JdbcPeminjamanRepository implements PeminjamanDAO {

    private final JdbcPeminjamanDAO dao =
            new JdbcPeminjamanDAO(Koneksi::baru, new JdbcAsetDAO(Koneksi::baru));

    @Override
    public void simpan(Peminjaman peminjaman) {
        dao.simpan(peminjaman);
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        return dao.cariById(id);
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        return dao.perbaruiStatus(id, status);
    }
}
