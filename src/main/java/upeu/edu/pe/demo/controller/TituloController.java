package upeu.edu.pe.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import upeu.edu.pe.demo.entity.Titulo;
import upeu.edu.pe.demo.service.TituloService;

@RestController
@RequestMapping("/api/titulos")
public class TituloController {

    private final TituloService tituloService;

    public TituloController(TituloService tituloService) { this.tituloService = tituloService; }

    @GetMapping
    public List<Titulo> list() { return tituloService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Titulo> get(@PathVariable Long id) {
        Titulo t = tituloService.findById(id);
        if (t == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(t);
    }

    @PostMapping
    public Titulo create(@RequestBody Titulo t) { return tituloService.save(t); }

    @PutMapping("/{id}")
    public ResponseEntity<Titulo> update(@PathVariable Long id, @RequestBody Titulo t) {
        Titulo existing = tituloService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        t.setId(id);
        return ResponseEntity.ok(tituloService.save(t));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tituloService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
