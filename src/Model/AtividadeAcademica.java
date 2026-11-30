package Model;

public class AtividadeAcademica {
    // Atributos da atividade
    private String tipo;
    private String descricao;

    // Construtor com as informações da atividade
    public AtividadeAcademica(String tipo, String descricao) {
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public String getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
