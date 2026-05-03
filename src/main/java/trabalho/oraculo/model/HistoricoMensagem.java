package trabalho.oraculo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_historico_mensagem")
public class HistoricoMensagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_mensagem", nullable = false)
    private Long idMensagem;

    @Column(name = "tipo_mensagem", nullable = false)
    private String tipoMensagem;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    public HistoricoMensagem() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getIdMensagem() { return idMensagem; }
    public void setIdMensagem(Long idMensagem) { this.idMensagem = idMensagem; }
    public String getTipoMensagem() { return tipoMensagem; }
    public void setTipoMensagem(String tipoMensagem) { this.tipoMensagem = tipoMensagem; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}