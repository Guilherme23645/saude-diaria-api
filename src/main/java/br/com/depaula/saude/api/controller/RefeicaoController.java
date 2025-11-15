package br.com.depaula.saude.api.controller;

import br.com.depaula.saude.api.model.Refeicao;
import br.com.depaula.saude.api.service.RefeicaoService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("refeicao")
public class RefeicaoController {

    private RefeicaoService refeicaoService;

    @Autowired
    public RefeicaoController (RefeicaoService refeicaoService) {
        this.refeicaoService = refeicaoService;
    }

    // Creation route
    @PostMapping
    public ResponseEntity<Refeicao> addRefeicao(@RequestBody Refeicao refeicao) {
        refeicaoService.addRefeicao(refeicao);
        return ResponseEntity.ok(refeicao);
    }

    // Retrieval route
    @GetMapping
    public ResponseEntity<Iterable<Refeicao>> findAllRefeicoes() {
        return ResponseEntity.ok(refeicaoService.findAllRefeicoes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Refeicao> findRefeicaoById(@PathVariable Long id) {
        return ResponseEntity.ok(refeicaoService.findRefeicaoById(id));
    }

    // Update route
    @PutMapping("/{id}")
    public ResponseEntity<Refeicao> updateRefeicao(@PathVariable Long id, @RequestBody Refeicao refeicao) {
        refeicaoService.updateRefeicao(id, refeicao);
        return ResponseEntity.ok(refeicao);
    }

    // Delete route
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRefeicao(@PathVariable Long id) {
        refeicaoService.deleteRefeicao(id);
        return ResponseEntity.ok().build();
    }
}
