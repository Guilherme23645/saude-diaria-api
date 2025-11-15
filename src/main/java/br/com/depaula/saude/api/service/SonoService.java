package br.com.depaula.saude.api.service;

import br.com.depaula.saude.api.model.Sono;
import br.com.depaula.saude.api.repository.SonoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SonoService {

    private SonoRepository sonoRepository;

    @Autowired
    public SonoService(SonoRepository sonoRepository) {
        this.sonoRepository = sonoRepository;
    }

    // Creation method
    public void addSono(Sono sono) {
        sonoRepository.save(sono);
    }

    // Retrieval method
    public Iterable<Sono> findAllSonos() {
        return sonoRepository.findAll();
    }

    public Sono findSonoById(Long id) {
        return sonoRepository.findById(id).get();
    }

    // Update method
    public void updateSono(Long id, Sono sono) {
        Optional<Sono> storedSono = sonoRepository.findById(id);
        if (storedSono.isPresent()) {
            storedSono.get().setHorasDormidas(sono.getHorasDormidas());
            storedSono.get().setData(sono.getData());
            storedSono.get().setQualidade(sono.getQualidade());
            sonoRepository.save(storedSono.get());
        }
    }

    // Delete method
    public void deleteSono(Long id) {
        Optional<Sono> storedSono = sonoRepository.findById(id);
        if (storedSono.isPresent()) {
            sonoRepository.deleteById(id);
        }
    }
}
