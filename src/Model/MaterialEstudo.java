package src.Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe de materiais de estudo compartilhados por usuários.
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

    // Atributos do material de estudo.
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

    // Construtor de hidratação utilizado pelo DAO ao recuperar dados do banco.
    public MaterialEstudo(String id, String autorEmail, String autorNome, String titulo, String descricao,
                          String disciplina, Tipo tipo, String link,
                          LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.titulo = titulo;
        this.descricao = descricao;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.link = link;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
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

    // Getter do id do material de estudo.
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

    // Getter da data de criação do material de estudo.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização do material de estudo.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Getter do título do material de estudo.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição do material de estudo.
    public String getDescricao() {
        return descricao;
    }

    // Getter da disciplina do material de estudo.
    public String getDisciplina() {
        return disciplina;
    }

    // Getter do tipo do material de estudo.
    public Tipo getTipo() {
        return tipo;
    }

    // Getter do link do material de estudo.
    public String getLink() {
        return link;
    }
}