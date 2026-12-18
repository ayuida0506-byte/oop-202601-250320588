package id.ac.upb.asetpinjam.api.common;

import java.util.List;

/** Pembungkus generik yang dapat dipakai ulang untuk hasil berhalaman. */
public record HasilHalaman<T>(List<T> item, int jumlah) {

    public static <T> HasilHalaman<T> dari(List<T> item) {
        return new HasilHalaman<>(List.copyOf(item), item.size());
    }
}
