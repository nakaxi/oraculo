package trabalho.oraculo.repository;

import trabalho.oraculo.model.TipoMensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface TipoMensagemRepository extends JpaRepository<TipoMensagem, Long> {

    // findBy
    Optional<TipoMensagem> findByDescricao(String descricao);
}
