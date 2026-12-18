package id.ac.upb.asetpinjam.api.peminjaman;

import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.time.LocalDateTime;

/** Bentuk respons peminjaman. */
public record PeminjamanResponse(
        String id,
        String peminjamId,
        String asetKode,
        LocalDateTime mulai,
        LocalDateTime selesai,
        StatusPeminjaman status) {

    public static PeminjamanResponse dari(Peminjaman peminjaman) {
        return new PeminjamanResponse(
                peminjaman.getId(),
                peminjaman.getPeminjam().id(),
                peminjaman.getAset().getKode(),
                peminjaman.getMulai(),
                peminjaman.getSelesai(),
                peminjaman.getStatus());
    }
}
