package trabalho.oraculo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;
import trabalho.oraculo.model.CursoFatec;
import trabalho.oraculo.service.CursoFatecService;

@Controller
@RequestMapping("/curso")
public class CursoFatecController {

    private final CursoFatecService service;

    public CursoFatecController(CursoFatecService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("cursos", service.listarTodos());
        return "curso/listar";
    }

    @GetMapping("/novo")
    public String novoForm(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("curso", new CursoFatec());
        return "curso/form";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        service.buscarPorId(id).ifPresent(c -> model.addAttribute("curso", c));
        return "curso/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute CursoFatec curso, HttpSession session) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        service.salvar(curso);
        return "redirect:/curso";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        service.excluir(id);
        return "redirect:/curso";
    }
}