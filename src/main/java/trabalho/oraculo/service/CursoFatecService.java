package trabalho.oraculo.service;

import trabalho.oraculo.model.CursoFatec;
import trabalho.oraculo.repository.CursoFatecRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoFatecService {

    private final CursoFatecRepository repository;

    public CursoFatecService(CursoFatecRepository repository) {
        this.repository = repository;
    }

    public List<CursoFatec> listarTodos() {
        return repository.findAll();
    }

    public Optional<CursoFatec> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public CursoFatec salvar(CursoFatec curso) {
        return repository.save(curso);
    }
    
    public void excluir(Long id) {
        repository.deleteById(id);
    }
}