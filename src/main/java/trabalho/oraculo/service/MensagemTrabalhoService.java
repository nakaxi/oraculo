package trabalho.oraculo.service;

import trabalho.oraculo.model.MensagemTrabalho;
import trabalho.oraculo.model.TipoMensagem;
import trabalho.oraculo.repository.MensagemTrabalhoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MensagemTrabalhoService {

    private final MensagemTrabalhoRepository repository;

    public MensagemTrabalhoService(MensagemTrabalhoRepository repository) {
        this.repository = repository;
    }

    public List<MensagemTrabalho> listarTodos() {
        return repository.findAll();
    }

    public Optional<MensagemTrabalho> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public List<MensagemTrabalho> buscarPorTipo(TipoMensagem tipo) {
        return repository.findByTipo(tipo);
    }

    public MensagemTrabalho salvar(MensagemTrabalho mensagem) {
        return repository.save(mensagem);
    }

    public MensagemTrabalho sortear(List<Long> idsHistorico) {
        if (idsHistorico == null || idsHistorico.isEmpty()) {
            idsHistorico = List.of(-1L);
        }
        return repository.sortearMensagem(idsHistorico);
    }

    public boolean tabelaPopulada() {
        return repository.count() > 0;
    }
}