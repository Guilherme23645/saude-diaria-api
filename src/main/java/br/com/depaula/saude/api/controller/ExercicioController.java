package br.com.depaula.saude.api.controller;

import br.com.depaula.saude.api.model.Exercicio;
import br.com.depaula.saude.api.service.ExercicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("exercicio")
public class ExercicioController {

    private ExercicioService exercicioService;

    @Autowired
    public ExercicioController (ExercicioService exercicioService) {
        this.exercicioService = exercicioService;
    }

    // Creation route
    @PostMapping
    public ResponseEntity<Exercicio> addExercicio(@RequestBody Exercicio exercicio) {
        exercicioService.addExercicio(exercicio);
        return ResponseEntity.ok(exercicio);
    }

    // Retrieval route
    @GetMapping
    public ResponseEntity<Iterable<Exercicio>> findAllExercicios() {
        return ResponseEntity.ok(exercicioService.findAllExercicios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Exercicio> findExercicioById(@PathVariable Long id) {
        return ResponseEntity.ok(exercicioService.findExercicioById(id));
    }

    // Update route
    @PutMapping("/{id}")
    public ResponseEntity<Exercicio> updateExercicio(@PathVariable Long id, @RequestBody Exercicio exercicio) {
        exercicioService.updateExercicio(id, exercicio);
        return ResponseEntity.ok(exercicio);
    }

    // Delete route
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExercicio(@PathVariable Long id) {
        exercicioService.deleteExercicio(id);
        return ResponseEntity.ok().build();
    }
}
