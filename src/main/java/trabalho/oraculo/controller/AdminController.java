package trabalho.oraculo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import trabalho.oraculo.service.UsuarioService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UsuarioService usuarioService;

    public AdminController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String loginForm() {
        return "admin/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String login,
                        @RequestParam String senha,
                        HttpSession session,
                        Model model) {
        if (usuarioService.validarLogin(login, senha)) {
            session.setAttribute("admin", true);
            return "redirect:/admin/painel";
        }
        model.addAttribute("erro", "Login ou senha inválidos.");
        return "admin/login";
    }

    @GetMapping("/painel")
    public String painel(HttpSession session) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        return "admin/painel";
    }
}