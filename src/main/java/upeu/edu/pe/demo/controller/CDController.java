package upeu.edu.pe.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import upeu.edu.pe.demo.entity.CD;
import upeu.edu.pe.demo.service.CDService;

@RestController
@RequestMapping("/api/cds")
public class CDController {

    private final CDService cdService;

    public CDController(CDService cdService) { this.cdService = cdService; }

    @GetMapping
    public List<CD> list() { return cdService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<CD> get(@PathVariable Long id) {
        CD c = cdService.findById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PostMapping
    public CD create(@RequestBody CD c) { return cdService.save(c); }

    @PutMapping("/{id}")
    public ResponseEntity<CD> update(@PathVariable Long id, @RequestBody CD c) {
        CD existing = cdService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        c.setId(id);
        return ResponseEntity.ok(cdService.save(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cdService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
