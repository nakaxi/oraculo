package trabalho.oraculo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import trabalho.oraculo.model.*;
import trabalho.oraculo.service.*;

import java.util.List;

@Controller
@RequestMapping("/oraculo")
public class OraculoController {

    private final TipoMensagemService tipoService;
    private final MensagemVidaPessoalService vidaService;
    private final MensagemTrabalhoService trabalhoService;
    private final MensagemEstudoService estudoService;
    private final HistoricoMensagemService historicoService;

    public OraculoController(TipoMensagemService tipoService,
                             MensagemVidaPessoalService vidaService,
                             MensagemTrabalhoService trabalhoService,
                             MensagemEstudoService estudoService,
                             HistoricoMensagemService historicoService) {
        this.tipoService = tipoService;
        this.vidaService = vidaService;
        this.trabalhoService = trabalhoService;
        this.estudoService = estudoService;
        this.historicoService = historicoService;
    }

    @GetMapping
    public String escolha(Model model) {
        model.addAttribute("tipos", tipoService.listarTodos());
        return "oraculo/escolha";
    }

    @GetMapping("/mensagem/{tipo}")
    public String mensagem(@PathVariable String tipo, Model model) {
        List<Long> historico = historicoService.buscarUltimosIds(tipo);

        String mensagem = switch (tipo) {
            case "Vida Pessoal" -> {
                MensagemVidaPessoal m = vidaService.sortear(historico);
                historicoService.registrar(m.getId(), tipo);
                yield m.getTexto();
            }
            case "Trabalho" -> {
                MensagemTrabalho m = trabalhoService.sortear(historico);
                historicoService.registrar(m.getId(), tipo);
                yield m.getTexto();
            }
            case "Estudo" -> {
                MensagemEstudo m = estudoService.sortear(historico);
                historicoService.registrar(m.getId(), tipo);
                yield m.getTexto();
            }
            default -> "Tipo inválido.";
        };

        model.addAttribute("mensagem", mensagem);
        model.addAttribute("tipo", tipo);
        return "oraculo/mensagem";
    }
}