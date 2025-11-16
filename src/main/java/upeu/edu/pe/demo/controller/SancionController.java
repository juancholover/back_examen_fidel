package upeu.edu.pe.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import upeu.edu.pe.demo.entity.Sancion;
import upeu.edu.pe.demo.service.SancionService;

@RestController
@RequestMapping("/api/sanciones")
public class SancionController {

    private final SancionService sancionService;

    public SancionController(SancionService sancionService) { this.sancionService = sancionService; }

    @GetMapping
    public List<Sancion> list() { return sancionService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Sancion> get(@PathVariable Long id) {
        Sancion s = sancionService.findById(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping
    public Sancion create(@RequestBody Sancion s) { return sancionService.save(s); }

    @PutMapping("/{id}")
    public ResponseEntity<Sancion> update(@PathVariable Long id, @RequestBody Sancion s) {
        Sancion existing = sancionService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        s.setId(id);
        return ResponseEntity.ok(sancionService.save(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        sancionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
