package upeu.edu.pe.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import upeu.edu.pe.demo.entity.Alquiler;
import upeu.edu.pe.demo.service.AlquilerService;

@RestController
@RequestMapping("/api/alquileres")
public class AlquilerController {

    private final AlquilerService alquilerService;

    public AlquilerController(AlquilerService alquilerService) { this.alquilerService = alquilerService; }

    @GetMapping
    public List<Alquiler> list() { return alquilerService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Alquiler> get(@PathVariable Long id) {
        Alquiler a = alquilerService.findById(id);
        if (a == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(a);
    }

    @PostMapping
    public Alquiler create(@RequestBody Alquiler a) { return alquilerService.save(a); }

    @PutMapping("/{id}")
    public ResponseEntity<Alquiler> update(@PathVariable Long id, @RequestBody Alquiler a) {
        Alquiler existing = alquilerService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        a.setId(id);
        return ResponseEntity.ok(alquilerService.save(a));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        alquilerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
