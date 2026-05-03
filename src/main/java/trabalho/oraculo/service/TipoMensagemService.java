package trabalho.oraculo.service;

import trabalho.oraculo.model.TipoMensagem;
import trabalho.oraculo.repository.TipoMensagemRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TipoMensagemService {

    private final TipoMensagemRepository repository;

    public TipoMensagemService(TipoMensagemRepository repository) {
        this.repository = repository;
    }

    public List<TipoMensagem> listarTodos() {
        return repository.findAll();
    }

    public Optional<TipoMensagem> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<TipoMensagem> buscarPorDescricao(String descricao) {
        return repository.findByDescricao(descricao);
    }

    public TipoMensagem salvar(TipoMensagem tipo) {
        return repository.save(tipo);
    }

    public boolean tabelaPopulada() {
        return repository.count() > 0;
    }
}