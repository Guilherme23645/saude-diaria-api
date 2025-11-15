package br.com.depaula.saude.api.controller;

import br.com.depaula.saude.api.model.Sono;
import br.com.depaula.saude.api.service.SonoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("sono")
public class SonoController {

    private SonoService sonoService;

    @Autowired
    public SonoController (SonoService sonoService) {
        this.sonoService = sonoService;
    }

    // Creation route
    @PostMapping
    public ResponseEntity<Sono> addSono(@RequestBody Sono sono) {
        sonoService.addSono(sono);
        return ResponseEntity.ok(sono);
    }

    // Retrieval route
    @GetMapping
    public ResponseEntity<Iterable<Sono>> findAllSonos() {
        return ResponseEntity.ok(sonoService.findAllSonos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sono> findSonoById(@PathVariable Long id) {
        return ResponseEntity.ok(sonoService.findSonoById(id));
    }

    // Update route
    @PutMapping("/{id}")
    public ResponseEntity<Sono> updateSono(@PathVariable Long id, @RequestBody Sono sono) {
        sonoService.updateSono(id, sono);
        return ResponseEntity.ok(sono);
    }

    // Delete route
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSono(@PathVariable Long id) {
        sonoService.deleteSono(id);
        return ResponseEntity.ok().build();
    }
}
