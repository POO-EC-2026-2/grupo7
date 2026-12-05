package Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe responsável por representar uma monitoria oferecida por um usuário.
public class Monitoria {
    // Atributos da classe.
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

    // Getter do id.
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

    // Getter da disciplina.
    public String getDisciplina() {
        return disciplina;
    }

    // Getter do título.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter da modalidade.
    public String getModalidade() {
        return modalidade;
    }

    // Getter do local ou link.
    public String getLocalOuLink() {
        return localOuLink;
    }

    // Getter da data de criação.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Setter da disciplina.
    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do título.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter da modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do local ou link.
    public void setLocalOuLink(String localOuLink) {
        this.localOuLink = localOuLink;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
