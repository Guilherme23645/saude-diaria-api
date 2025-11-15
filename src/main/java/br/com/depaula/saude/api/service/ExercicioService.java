package br.com.depaula.saude.api.service;

import br.com.depaula.saude.api.model.Exercicio;
import br.com.depaula.saude.api.repository.ExercicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExercicioService {

    private ExercicioRepository exercicioRepository;

    @Autowired
    public ExercicioService(ExercicioRepository exercicioRepository) {
        this.exercicioRepository = exercicioRepository;
    }

    // Creation method
    public void addExercicio(Exercicio exercicio) {
        exercicioRepository.save(exercicio);
    }

    // Retrival methods
    public Iterable<Exercicio> findAllExercicios() {
        return exercicioRepository.findAll();
    }

    public Exercicio findExercicioById(Long id) {
        return exercicioRepository.findById(id).get();
    }

    // Update method
    public void updateExercicio(Long id, Exercicio exercicio) {
        Optional<Exercicio> storedExercicio = exercicioRepository.findById(id);
        if (storedExercicio.isPresent()) {
            storedExercicio.get().setCarga(exercicio.getCarga());
            storedExercicio.get().setNome(exercicio.getNome());
            storedExercicio.get().setSeries(exercicio.getSeries());
            storedExercicio.get().setRepeticoes(exercicio.getRepeticoes());
            storedExercicio.get().setTempo(exercicio.getTempo());
            storedExercicio.get().setData(exercicio.getData());
            exercicioRepository.save(storedExercicio.get());
        }
    }

    // Delete method
    public void deleteExercicio(Long id) {
        Optional<Exercicio> storedExercicio = exercicioRepository.findById(id);
        if (storedExercicio.isPresent()) {
            exercicioRepository.deleteById(id);
        }
    }
}
