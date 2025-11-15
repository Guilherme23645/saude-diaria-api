package br.com.depaula.saude.api.service;

import br.com.depaula.saude.api.model.Refeicao;
import br.com.depaula.saude.api.repository.RefeicaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RefeicaoService {

    private RefeicaoRepository refeicaoRepository;

    @Autowired
    public RefeicaoService(RefeicaoRepository refeicaoRepository) {
        this.refeicaoRepository = refeicaoRepository;
    }

    // Creation method
    public void addRefeicao(Refeicao refeicao) {
        refeicaoRepository.save(refeicao);
    }

    // Retrieval methods
    public Iterable<Refeicao> findAllRefeicoes() {
        return refeicaoRepository.findAll();
    }

    public Refeicao findRefeicaoById(Long id) {
        return refeicaoRepository.findById(id).get();
    }

    // Update method
    public void updateRefeicao(Long id, Refeicao refeicao) {
        Optional<Refeicao> storedRefeicao = refeicaoRepository.findById(id);
        if (storedRefeicao.isPresent()) {
            storedRefeicao.get().setNome(refeicao.getNome());
            storedRefeicao.get().setTipo(refeicao.getTipo());
            storedRefeicao.get().setQuantidade(refeicao.getQuantidade());
            storedRefeicao.get().setData(refeicao.getData());
            refeicaoRepository.save(storedRefeicao.get());
        }
    }

    // Delete method
    public void deleteRefeicao(Long id) {
        Optional<Refeicao> storedRefeicao = refeicaoRepository.findById(id);
        if (storedRefeicao.isPresent()) {
            refeicaoRepository.deleteById(id);
        }
    }
}
