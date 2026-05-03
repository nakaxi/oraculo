package trabalho.oraculo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import trabalho.oraculo.model.Candidato;
import trabalho.oraculo.model.CursoFatec;
import trabalho.oraculo.service.CandidatoService;
import trabalho.oraculo.service.CursoFatecService;

import java.util.Optional;

@Controller
@RequestMapping("/candidato")
public class CandidatoController {

    private final CandidatoService candidatoService;
    private final CursoFatecService cursoService;

    public CandidatoController(CandidatoService candidatoService,
                                CursoFatecService cursoService) {
        this.candidatoService = candidatoService;
        this.cursoService = cursoService;
    }

    @GetMapping("/cadastro")
    public String form(Model model) {
        model.addAttribute("candidato", new Candidato());
        model.addAttribute("cursos", cursoService.listarTodos());
        return "candidato/cadastro";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Candidato candidato,
                         @RequestParam Long cursoId) {
        Optional<CursoFatec> curso = cursoService.buscarPorId(cursoId);
        curso.ifPresent(candidato::setCursoInteresse);
        candidatoService.salvar(candidato);
        return "candidato/sucesso";
    }

    @GetMapping("/sucesso")
    public String sucesso() {
        return "candidato/sucesso";
    }
}