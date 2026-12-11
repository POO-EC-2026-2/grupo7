package src.Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe de monitorias oferecidas por um usuário.
public class Monitoria {
    // Atributos da monitoria.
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

    // Construtor com as informações necessárias para criar uma monitoria.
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

    // Construtor de hidratação utilizado pelo DAO ao recuperar dados do banco.
    public Monitoria(String id, String autorEmail, String autorNome, String disciplina, String titulo,
                     String descricao, String modalidade, String localOuLink,
                     LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.disciplina = disciplina;
        this.titulo = titulo;
        this.descricao = descricao;
        this.modalidade = modalidade;
        this.localOuLink = localOuLink;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    // Getter do id da monitoria.
    public String getId() {
        return id;
    }

    // Getter do email do autor.
    public String getAutorEmail() {
        return autorEmail;
    }

    // Getter do nome do autor.
    public String getAutorNome() {
        return autorNome;
    }

    // Getter da disciplina da monitoria.
    public String getDisciplina() {
        return disciplina;
    }

    // Getter do título da monitoria.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição da monitoria.
    public String getDescricao() {
        return descricao;
    }

    // Getter da modalidade da monitoria.
    public String getModalidade() {
        return modalidade;
    }

    // Getter do local ou link da monitoria.
    public String getLocalOuLink() {
        return localOuLink;
    }

    // Getter da data de criação da monitoria.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização da monitoria.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Setter da disciplina da monitoria.
    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do título da monitoria.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter da descrição da monitoria.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter da modalidade da monitoria.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do local ou link da monitoria.
    public void setLocalOuLink(String localOuLink) {
        this.localOuLink = localOuLink;
        this.dataAtualizacao = LocalDateTime.now();
    }
}