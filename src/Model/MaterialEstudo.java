package Model;

import java.time.LocalDateTime;
import java.util.UUID;

public class MaterialEstudo {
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

    // Método utilizado para atualizar atualizar dados.
    public void atualizarDados(String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.disciplina = disciplina;
        this.tipo = tipo;
        this.link = link;
        this.dataAtualizacao = LocalDateTime.now();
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

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getLink() {
        return link;
    }
}
