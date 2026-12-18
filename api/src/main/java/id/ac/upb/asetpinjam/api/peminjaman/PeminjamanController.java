package id.ac.upb.asetpinjam.api.peminjaman;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint REST untuk siklus peminjaman. */
@RestController
@RequestMapping("/api/peminjaman")
public class PeminjamanController {

    private final PeminjamanService service;

    public PeminjamanController(PeminjamanService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PeminjamanResponse> ajukan(@Valid @RequestBody PeminjamanRequest request) {
        return ResponseEntity.status(201).body(service.ajukan(request));
    }

    @PostMapping("/{id}/setujui")
    public PeminjamanResponse setujui(@PathVariable String id) {
        return service.setujui(id);
    }

    @PostMapping("/{id}/pinjam")
    public PeminjamanResponse pinjam(@PathVariable String id) {
        return service.pinjam(id);
    }

    @PostMapping("/{id}/kembalikan")
    public PeminjamanResponse kembalikan(@PathVariable String id) {
        return service.kembalikan(id);
    }
}
