package trabalho.oraculo.service;

import trabalho.oraculo.model.Candidato;
import trabalho.oraculo.model.CursoFatec;
import trabalho.oraculo.repository.CandidatoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CandidatoService {

    private final CandidatoRepository repository;

    public CandidatoService(CandidatoRepository repository) {
        this.repository = repository;
    }

    public Candidato salvar(Candidato candidato) {
        return repository.save(candidato);
    }

    public Optional<Candidato> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<Candidato> buscarPorCurso(CursoFatec curso) {
        return repository.findByCursoInteresse(curso);
    }

    public List<Candidato> buscarPorBairro(String bairro) {
        return repository.findByBairroOrderByNomeCompleto(bairro);
    }

    public List<Candidato> listarOrdenadoPorCurso() {
        return repository.findAllOrderByCurso();
    }

    public List<Candidato> listarOrdenadoPorBairro() {
        return repository.findAllOrderByBairro();
    }

    public List<Candidato> primeiros10() {
        return repository.findPrimeiros10();
    }

    public List<Candidato> ultimos10() {
        return repository.findUltimos10();
    }
}