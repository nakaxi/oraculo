package trabalho.oraculo.repository;

import trabalho.oraculo.model.CursoFatec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CursoFatecRepository extends JpaRepository<CursoFatec, Long> {

    // findBy
    Optional<CursoFatec> findByNome(String nome);
}