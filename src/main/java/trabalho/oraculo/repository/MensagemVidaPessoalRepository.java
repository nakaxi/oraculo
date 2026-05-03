package trabalho.oraculo.repository;

import trabalho.oraculo.model.MensagemVidaPessoal;
import trabalho.oraculo.model.TipoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensagemVidaPessoalRepository extends JpaRepository<MensagemVidaPessoal, Long> {

    // findBy
    List<MensagemVidaPessoal> findByTipo(TipoMensagem tipo);

    // JPQL
    @Query("SELECT m FROM MensagemVidaPessoal m WHERE m.id NOT IN :ids")
    List<MensagemVidaPessoal> findMensagensForaDoHistorico(@Param("ids") List<Long> ids);

    // Native Query
    @Query(value = "SELECT TOP 1 * FROM tb_mensagem_vida_pessoal WHERE id NOT IN (:ids) ORDER BY NEWID()", nativeQuery = true)
    MensagemVidaPessoal sortearMensagem(@Param("ids") List<Long> ids);
}