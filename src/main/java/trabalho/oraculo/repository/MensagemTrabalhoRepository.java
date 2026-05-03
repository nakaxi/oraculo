package trabalho.oraculo.repository;

import trabalho.oraculo.model.MensagemTrabalho;
import trabalho.oraculo.model.TipoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MensagemTrabalhoRepository extends JpaRepository<MensagemTrabalho, Long> {

    // findBy
    List<MensagemTrabalho> findByTipo(TipoMensagem tipo);

    // JPQL
    @Query("SELECT m FROM MensagemTrabalho m WHERE m.id NOT IN :ids")
    List<MensagemTrabalho> findMensagensForaDoHistorico(@Param("ids") List<Long> ids);

    // Native Query
    @Query(value = "SELECT TOP 1 * FROM tb_mensagem_trabalho WHERE id NOT IN (:ids) ORDER BY NEWID()", nativeQuery = true)
    MensagemTrabalho sortearMensagem(@Param("ids") List<Long> ids);
}