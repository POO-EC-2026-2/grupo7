package src.Model;

// Classe da entidade atividade.
public class AtividadeAcademica {
    // Atributos da atividade.
    private String tipo;
    private String descricao;

    // Construtor com as informações da atividade.
    public AtividadeAcademica(String tipo, String descricao) {
        this.tipo = tipo;
        this.descricao = descricao;
    }

    // Getter do tipo de atividade.
    public String getTipo() {
        return tipo;
    }

    // Getter da descrição da atividade.
    public String getDescricao() {
        return descricao;
    }

    // Setter do tipo de atividade.
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Setter da descrição da atividade.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
