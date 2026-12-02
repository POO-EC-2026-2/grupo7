package Model;

// Biblioteca
import java.util.UUID;

public class Campeonato {
    private final String id;
    private String nome;
    private String modalidade;
    private String descricao;
    private String periodo;
    private String status;

    public Campeonato(String nome, String modalidade, String descricao, String periodo, String status) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.modalidade = modalidade;
        this.descricao = descricao;
        this.periodo = periodo;
        this.status = status;
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getModalidade() {
        return modalidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getPeriodo() {
        return periodo;
    }

    public String getStatus() {
        return status;
    }

    // Métodos Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método utilizado para atualizar modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método utilizado para atualizar periodo.
    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    // Método utilizado para atualizar status.
    public void setStatus(String status) {
        this.status = status;
    }
}
