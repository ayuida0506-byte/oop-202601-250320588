package id.ac.upb.asetpinjam.api.peminjaman;

import id.ac.upb.asetpinjam.api.aset.AsetRepository;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.dao.PeminjamanDAO;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.springframework.stereotype.Service;

/** Aplikasi peminjaman: mengambil aset, membuat domain, lalu menyimpan lewat DAO. */
@Service
public class PeminjamanService {

    private final AsetRepository asetRepository;
    private final PeminjamanDAO peminjamanDao;
    private final JadwalPeminjaman jadwal;

    public PeminjamanService(AsetRepository asetRepository, PeminjamanDAO peminjamanDao) {
        this.asetRepository = asetRepository;
        this.peminjamanDao = peminjamanDao;
        this.jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
    }

    public PeminjamanResponse ajukan(PeminjamanRequest request) {
        var aset = asetRepository.cariByKode(request.asetKode())
                .orElseThrow(() -> new AsetTidakDitemukanException(request.asetKode()));
        Peminjaman peminjaman = new Peminjaman(
                request.id(),
                new Peminjam(request.peminjamId(), request.peminjamNama()),
                aset,
                request.mulai(),
                request.selesai());
        jadwal.ajukan(peminjaman);
        peminjamanDao.simpan(peminjaman);
        return PeminjamanResponse.dari(peminjaman);
    }

    public PeminjamanResponse ubahStatus(String id, StatusPeminjaman status) {
        Peminjaman peminjaman = peminjamanDao.cariById(id)
                .orElseThrow(() -> new PeminjamanTidakDitemukanException(id));
        peminjaman.ubahStatus(status);
        peminjamanDao.perbaruiStatus(id, status);
        return PeminjamanResponse.dari(peminjaman);
    }

    public PeminjamanResponse setujui(String id) {
        return ubahStatus(id, StatusPeminjaman.DISETUJUI);
    }

    public PeminjamanResponse pinjam(String id) {
        return ubahStatus(id, StatusPeminjaman.DIPINJAM);
    }

    public PeminjamanResponse kembalikan(String id) {
        Peminjaman peminjaman = peminjamanDao.cariById(id)
                .orElseThrow(() -> new PeminjamanTidakDitemukanException(id));
        peminjaman.ubahStatus(StatusPeminjaman.DIKEMBALIKAN);
        peminjamanDao.perbaruiStatus(id, StatusPeminjaman.DIKEMBALIKAN);
        return PeminjamanResponse.dari(peminjaman);
    }
}
