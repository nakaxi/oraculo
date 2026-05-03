package trabalho.oraculo.repository;

import trabalho.oraculo.model.Candidato;
import trabalho.oraculo.model.CursoFatec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CandidatoRepository extends JpaRepository<Candidato, Long> {

    // findBy
    List<Candidato> findByCursoInteresse(CursoFatec curso);
    List<Candidato> findByBairroOrderByNomeCompleto(String bairro);

    // JPQL - todos ordenados por curso
    @Query("SELECT c FROM Candidato c ORDER BY c.cursoInteresse.nome")
    List<Candidato> findAllOrderByCurso();

    // JPQL - todos ordenados por bairro
    @Query("SELECT c FROM Candidato c ORDER BY c.bairro")
    List<Candidato> findAllOrderByBairro();

    // Native Query - 10 primeiros cadastrados
    @Query(value = "SELECT TOP 10 * FROM tb_candidato ORDER BY data_cadastro ASC", nativeQuery = true)
    List<Candidato> findPrimeiros10();

    // Native Query - 10 últimos cadastrados
    @Query(value = "SELECT TOP 10 * FROM tb_candidato ORDER BY data_cadastro DESC", nativeQuery = true)
    List<Candidato> findUltimos10();
}