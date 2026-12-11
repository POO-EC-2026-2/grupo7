package src.Model;

import java.util.UUID;

// Classe responsável por representar um campeonato e suas informações.
public class Campeonato {
    // Atributos da classe.
    private final String id;
    private String nome;
    private String modalidade;
    private String descricao;
    private String periodo;
    private String status;

    // Construtor com as informações necessárias para criar um campeonato.
    public Campeonato(String nome, String modalidade, String descricao, String periodo, String status) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.modalidade = modalidade;
        this.descricao = descricao;
        this.periodo = periodo;
        this.status = status;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter do nome.
    public String getNome() {
        return nome;
    }

    // Getter da modalidade.
    public String getModalidade() {
        return modalidade;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter do período.
    public String getPeriodo() {
        return periodo;
    }

    // Getter do status.
    public String getStatus() {
        return status;
    }

    // Setter do nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter do período.
    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    // Setter do status.
    public void setStatus(String status) {
        this.status = status;
    }
}
