package id.ac.upb.asetpinjam.api.peminjaman;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

/** Permintaan ajukan peminjaman melalui REST. */
public record PeminjamanRequest(
        @NotBlank String id,
        @NotBlank String peminjamId,
        @NotBlank String peminjamNama,
        @NotBlank String asetKode,
        @NotNull LocalDateTime mulai,
        @NotNull LocalDateTime selesai) {
}
