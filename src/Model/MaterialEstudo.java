package Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe responsável por representar materiais de estudo compartilhados por usuários.
public class MaterialEstudo {
    // Tipos de material de estudo disponíveis.
    public enum Tipo {
        RESUMO,
        LISTA_EXERCICIOS,
        APOSTILA,
        SLIDES,
        VIDEO_AULA,
        ARTIGO,
        LIVRO,
        OUTRO
    }

    // Atributos da classe.
    private final String id;
    private final String autorEmail;
    private final String autorNome;
    private final LocalDateTime dataCriacao;

    private String titulo;
    private String descricao;
    private String disciplina;
    private Tipo tipo;
    private String link;
    private LocalDateTime dataAtualizacao;

    // Construtor com as informações necessárias para criar um material de estudo.
    public MaterialEstudo(String autorEmail, String autorNome, String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        this.id = UUID.randomUUID().toString();
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = this.dataCriacao;

        this.titulo = titulo;
        this.descricao = descricao;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.link = link;
    }

    // Método utilizado para atualizar as informações do material de estudo.
    public void atualizarDados(String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.link = link;
        this.dataAtualizacao = LocalDateTime.now();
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

    // Getter da data de criação.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Getter do título.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter da disciplina.
    public String getDisciplina() {
        return disciplina;
    }

    // Getter do tipo.
    public Tipo getTipo() {
        return tipo;
    }

    // Getter do link.
    public String getLink() {
        return link;
    }
}
