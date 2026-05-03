package trabalho.oraculo.service;

import trabalho.oraculo.model.HistoricoMensagem;
import trabalho.oraculo.repository.HistoricoMensagemRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class HistoricoMensagemService {

    private final HistoricoMensagemRepository repository;

    public HistoricoMensagemService(HistoricoMensagemRepository repository) {
        this.repository = repository;
    }

    public List<Long> buscarUltimosIds(String tipo) {
        return repository.findUltimosIdsPorTipo(tipo);
    }

    public void registrar(Long idMensagem, String tipo) {
        // Mantém apenas as 3 últimas ocorrências
        List<HistoricoMensagem> historico = repository
                .findByTipoMensagemOrderByDataHoraDesc(tipo);

        if (historico.size() >= 3) {
            // Remove o mais antigo
            repository.delete(historico.get(historico.size() - 1));
        }

        HistoricoMensagem novo = new HistoricoMensagem();
        novo.setIdMensagem(idMensagem);
        novo.setTipoMensagem(tipo);
        novo.setDataHora(LocalDateTime.now());
        repository.save(novo);
    }
}