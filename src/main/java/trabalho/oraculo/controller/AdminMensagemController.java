package trabalho.oraculo.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import trabalho.oraculo.model.*;
import trabalho.oraculo.service.*;

@Controller
@RequestMapping("/cadastraTipo")
public class AdminMensagemController {

    private final TipoMensagemService tipoService;
    private final MensagemVidaPessoalService vidaService;
    private final MensagemTrabalhoService trabalhoService;
    private final MensagemEstudoService estudoService;

    public AdminMensagemController(TipoMensagemService tipoService,
                                   MensagemVidaPessoalService vidaService,
                                   MensagemTrabalhoService trabalhoService,
                                   MensagemEstudoService estudoService) {
        this.tipoService = tipoService;
        this.vidaService = vidaService;
        this.trabalhoService = trabalhoService;
        this.estudoService = estudoService;
    }

    @GetMapping("/painel")
    public String painel(HttpSession session, Model model) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        model.addAttribute("tipos", tipoService.listarTodos());
        model.addAttribute("vida", vidaService.listarTodos());
        model.addAttribute("trabalho", trabalhoService.listarTodos());
        model.addAttribute("estudo", estudoService.listarTodos());
        return "admin/painelMensagem";
    }

    @PostMapping("/salvar")
    public String salvar(@RequestParam String texto,
                         @RequestParam String tipoDesc,
                         HttpSession session) {
        if (session.getAttribute("admin") == null)
            return "redirect:/admin";
        TipoMensagem tipo = tipoService.buscarPorDescricao(tipoDesc).orElse(null);
        if (tipo == null) return "redirect:/cadastraTipo/painel";
        switch (tipoDesc) {
            case "Vida Pessoal" -> {
                MensagemVidaPessoal m = new MensagemVidaPessoal();
                m.setTexto(texto); m.setTipo(tipo);
                vidaService.salvar(m);
            }
            case "Trabalho" -> {
                MensagemTrabalho m = new MensagemTrabalho();
                m.setTexto(texto); m.setTipo(tipo);
                trabalhoService.salvar(m);
            }
            case "Estudo" -> {
                MensagemEstudo m = new MensagemEstudo();
                m.setTexto(texto); m.setTipo(tipo);
                estudoService.salvar(m);
            }
        }
        return "redirect:/cadastraTipo/painel";
    }
}