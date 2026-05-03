package trabalho.oraculo.service;

import trabalho.oraculo.model.Usuario;
import trabalho.oraculo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public boolean validarLogin(String login, String senha) {
        Optional<Usuario> usuario = repository.validarLogin(login, senha);
        return usuario.isPresent();
    }
}