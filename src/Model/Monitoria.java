package Model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Monitoria {
    private final String id;
    private final String autorEmail;
    private final String autorNome;
    private final LocalDateTime dataCriacao;

    private String disciplina;
    private String titulo;
    private String descricao;
    private String modalidade;
    private String localOuLink;
    private LocalDateTime dataAtualizacao;

    public Monitoria(String autorEmail, String autorNome, String disciplina, String titulo, String descricao, String modalidade, String localOuLink) {
        this.id = UUID.randomUUID().toString();
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.disciplina = disciplina;
        this.titulo = titulo;
        this.descricao = descricao;
        this.modalidade = modalidade;
        this.localOuLink = localOuLink;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = dataCriacao;
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getAutorEmail() {
        return autorEmail;
    }

    public String getAutorNome() {
        return autorNome;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getModalidade() {
        return modalidade;
    }

    public String getLocalOuLink() {
        return localOuLink;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Métodos Setters
    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para atualizar titulo.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para atualizar modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para atualizar local ou link.
    public void setLocalOuLink(String localOuLink) {
        this.localOuLink = localOuLink;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
