package trabalho.oraculo.repository;

import trabalho.oraculo.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // findBy
    Optional<Usuario> findByLogin(String login);

    // Native Query - validação de login (será chamada pela Procedure)
    @Query(value = "SELECT * FROM tb_usuario WHERE login = :login AND senha = :senha", nativeQuery = true)
    Optional<Usuario> validarLogin(@Param("login") String login, @Param("senha") String senha);
}