package trabalho.oraculo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import trabalho.oraculo.model.CursoFatec;
import trabalho.oraculo.service.CandidatoService;
import trabalho.oraculo.service.CursoFatecService;

import java.util.Optional;

@Controller
@RequestMapping("/consultaCandidatos")
public class AdminCandidatoController {

    private final CandidatoService candidatoService;
    private final CursoFatecService cursoService;

    public AdminCandidatoController(CandidatoService candidatoService,
                                    CursoFatecService cursoService) {
        this.candidatoService = candidatoService;
        this.cursoService = cursoService;
    }

    @GetMapping("/painel")
    public String painel(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("cursos", cursoService.listarTodos());
        model.addAttribute("candidatos", candidatoService.listarOrdenadoPorCurso());
        return "admin/painelCandidato";
    }

    @GetMapping("/porCurso/{id}")
    public String porCurso(@PathVariable Long id, HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        Optional<CursoFatec> curso = cursoService.buscarPorId(id);
        curso.ifPresent(c -> model.addAttribute("candidatos", candidatoService.buscarPorCurso(c)));
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }

    @GetMapping("/porBairro")
    public String porBairro(@RequestParam String bairro, HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("candidatos", candidatoService.buscarPorBairro(bairro));
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }

    @GetMapping("/ordenadoPorCurso")
    public String ordenadoPorCurso(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("candidatos", candidatoService.listarOrdenadoPorCurso());
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }

    @GetMapping("/ordenadoPorBairro")
    public String ordenadoPorBairro(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("candidatos", candidatoService.listarOrdenadoPorBairro());
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }

    @GetMapping("/primeiros10")
    public String primeiros10(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("candidatos", candidatoService.primeiros10());
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }

    @GetMapping("/ultimos10")
    public String ultimos10(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("candidatos", candidatoService.ultimos10());
        model.addAttribute("cursos", cursoService.listarTodos());
        return "admin/painelCandidato";
    }
}