package trabalho.oraculo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_mensagem_vida_pessoal")
public class MensagemVidaPessoal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 500)
    private String texto;

    @ManyToOne
    @JoinColumn(name = "id_tipo_mensagem", nullable = false)
    private TipoMensagem tipo;

    public MensagemVidaPessoal() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTexto() { return texto; }
    public void setTexto(String texto) { this.texto = texto; }
    public TipoMensagem getTipo() { return tipo; }
    public void setTipo(TipoMensagem tipo) { this.tipo = tipo; }
}