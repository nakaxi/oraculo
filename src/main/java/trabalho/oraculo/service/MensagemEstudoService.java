package trabalho.oraculo.service;

import trabalho.oraculo.model.MensagemEstudo;
import trabalho.oraculo.model.TipoMensagem;
import trabalho.oraculo.repository.MensagemEstudoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MensagemEstudoService {

    private final MensagemEstudoRepository repository;

    public MensagemEstudoService(MensagemEstudoRepository repository) {
        this.repository = repository;
    }

    public List<MensagemEstudo> listarTodos() {
        return repository.findAll();
    }

    public Optional<MensagemEstudo> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<MensagemEstudo> buscarPorTipo(TipoMensagem tipo) {
        return repository.findByTipo(tipo);
    }

    public MensagemEstudo salvar(MensagemEstudo mensagem) {
        return repository.save(mensagem);
    }

    public MensagemEstudo sortear(List<Long> idsHistorico) {
        if (idsHistorico == null || idsHistorico.isEmpty()) {
            idsHistorico = List.of(-1L);
        }
        return repository.sortearMensagem(idsHistorico);
    }

    public boolean tabelaPopulada() {
        return repository.count() > 0;
    }
}