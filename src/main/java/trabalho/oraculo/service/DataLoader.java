package trabalho.oraculo.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.util.ResourceUtils;
import trabalho.oraculo.model.MensagemEstudo;
import trabalho.oraculo.model.MensagemTrabalho;
import trabalho.oraculo.model.MensagemVidaPessoal;
import trabalho.oraculo.model.TipoMensagem;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;


@Component
public class DataLoader {

    private final TipoMensagemService tipoService;
    private final MensagemVidaPessoalService vidaService;
    private final MensagemTrabalhoService trabalhoService;
    private final MensagemEstudoService estudoService;

    public DataLoader(TipoMensagemService tipoService,
                      MensagemVidaPessoalService vidaService,
                      MensagemTrabalhoService trabalhoService,
                      MensagemEstudoService estudoService) {
        this.tipoService = tipoService;
        this.vidaService = vidaService;
        this.trabalhoService = trabalhoService;
        this.estudoService = estudoService;
    }

    @PostConstruct
    public void carregar() {
        carregarTipos();
        carregarVidaPessoal();
        carregarTrabalho();
        carregarEstudo();
    }

    private void carregarTipos() {
        if (tipoService.tabelaPopulada()) return;
        try {
            File arquivo = ResourceUtils.getFile("classpath:txts/tipos.txt");
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    TipoMensagem tipo = new TipoMensagem();
                    tipo.setDescricao(linha.trim());
                    tipoService.salvar(tipo);
                }
            }
            br.close();
        } catch (Exception e) {
            System.err.println("Erro ao carregar tipos: " + e.getMessage());
        }
    }

    private void carregarVidaPessoal() {
        if (vidaService.tabelaPopulada()) return;
        TipoMensagem tipo = tipoService.buscarPorDescricao("Vida Pessoal").orElse(null);
        if (tipo == null) return;
        try {
            File arquivo = ResourceUtils.getFile("classpath:txts/vida_pessoal.txt");
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    MensagemVidaPessoal msg = new MensagemVidaPessoal();
                    msg.setTexto(linha.trim());
                    msg.setTipo(tipo);
                    vidaService.salvar(msg);
                }
            }
            br.close();
        } catch (Exception e) {
            System.err.println("Erro ao carregar vida pessoal: " + e.getMessage());
        }
    }

    private void carregarTrabalho() {
        if (trabalhoService.tabelaPopulada()) return;
        TipoMensagem tipo = tipoService.buscarPorDescricao("Trabalho").orElse(null);
        if (tipo == null) return;
        try {
            File arquivo = ResourceUtils.getFile("classpath:txts/trabalho.txt");
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    MensagemTrabalho msg = new MensagemTrabalho();
                    msg.setTexto(linha.trim());
                    msg.setTipo(tipo);
                    trabalhoService.salvar(msg);
                }
            }
            br.close();
        } catch (Exception e) {
            System.err.println("Erro ao carregar trabalho: " + e.getMessage());
        }
    }

    private void carregarEstudo() {
        if (estudoService.tabelaPopulada()) return;
        TipoMensagem tipo = tipoService.buscarPorDescricao("Estudo").orElse(null);
        if (tipo == null) return;
        try {
            File arquivo = ResourceUtils.getFile("classpath:txts/estudo.txt");
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;
            while ((linha = br.readLine()) != null) {
                if (!linha.isBlank()) {
                    MensagemEstudo msg = new MensagemEstudo();
                    msg.setTexto(linha.trim());
                    msg.setTipo(tipo);
                    estudoService.salvar(msg);
                }
            }
            br.close();
        } catch (Exception e) {
            System.err.println("Erro ao carregar estudo: " + e.getMessage());
        }
    }
}