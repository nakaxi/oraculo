package trabalho.oraculo.repository;

import trabalho.oraculo.model.MensagemEstudo;
import trabalho.oraculo.model.TipoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensagemEstudoRepository extends JpaRepository<MensagemEstudo, Long> {

    // findBy
    List<MensagemEstudo> findByTipo(TipoMensagem tipo);

    // JPQL
    @Query("SELECT m FROM MensagemEstudo m WHERE m.id NOT IN :ids")
    List<MensagemEstudo> findMensagensForaDoHistorico(@Param("ids") List<Long> ids);

    // Native Query
    @Query(value = "SELECT TOP 1 * FROM tb_mensagem_estudo WHERE id NOT IN (:ids) ORDER BY NEWID()", nativeQuery = true)
    MensagemEstudo sortearMensagem(@Param("ids") List<Long> ids);
}