package trabalho.oraculo.service;

import trabalho.oraculo.model.MensagemVidaPessoal;
import trabalho.oraculo.model.TipoMensagem;
import trabalho.oraculo.repository.MensagemVidaPessoalRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MensagemVidaPessoalService {

    private final MensagemVidaPessoalRepository repository;

    public MensagemVidaPessoalService(MensagemVidaPessoalRepository repository) {
        this.repository = repository;
    }

    public List<MensagemVidaPessoal> listarTodos() {
        return repository.findAll();
    }

    public Optional<MensagemVidaPessoal> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<MensagemVidaPessoal> buscarPorTipo(TipoMensagem tipo) {
        return repository.findByTipo(tipo);
    }

    public MensagemVidaPessoal salvar(MensagemVidaPessoal mensagem) {
        return repository.save(mensagem);
    }

    public MensagemVidaPessoal sortear(List<Long> idsHistorico) {
        if (idsHistorico == null || idsHistorico.isEmpty()) {
            idsHistorico = List.of(-1L);
        }
        return repository.sortearMensagem(idsHistorico);
    }

    public boolean tabelaPopulada() {
        return repository.count() > 0;
    }
}