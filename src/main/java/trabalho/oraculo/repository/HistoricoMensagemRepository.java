package trabalho.oraculo.repository;

import trabalho.oraculo.model.HistoricoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface HistoricoMensagemRepository extends JpaRepository<HistoricoMensagem, Long> {

    // findBy
    List<HistoricoMensagem> findByTipoMensagemOrderByDataHoraDesc(String tipoMensagem);

    // JPQL - busca os ids das últimas 3 mensagens de um tipo
    @Query("SELECT h.idMensagem FROM HistoricoMensagem h WHERE h.tipoMensagem = :tipo ORDER BY h.dataHora DESC")
    List<Long> findUltimosIdsPorTipo(@Param("tipo") String tipo);

    // Native Query - conta registros por tipo
    @Query(value = "SELECT COUNT(*) FROM tb_historico_mensagem WHERE tipo_mensagem = :tipo", nativeQuery = true)
    int countByTipo(@Param("tipo") String tipo);
}