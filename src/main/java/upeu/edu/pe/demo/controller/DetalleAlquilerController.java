package upeu.edu.pe.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import upeu.edu.pe.demo.entity.DetalleAlquiler;
import upeu.edu.pe.demo.service.DetalleAlquilerService;

@RestController
@RequestMapping("/api/detalle-alquiler")
public class DetalleAlquilerController {

    private final DetalleAlquilerService detalleService;

    public DetalleAlquilerController(DetalleAlquilerService detalleService) { this.detalleService = detalleService; }

    @GetMapping
    public List<DetalleAlquiler> list() { return detalleService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<DetalleAlquiler> get(@PathVariable Long id) {
        DetalleAlquiler d = detalleService.findById(id);
        if (d == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(d);
    }

    @PostMapping
    public DetalleAlquiler create(@RequestBody DetalleAlquiler d) { return detalleService.save(d); }

    @PutMapping("/{id}")
    public ResponseEntity<DetalleAlquiler> update(@PathVariable Long id, @RequestBody DetalleAlquiler d) {
        DetalleAlquiler existing = detalleService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        d.setId(id);
        return ResponseEntity.ok(detalleService.save(d));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        detalleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
