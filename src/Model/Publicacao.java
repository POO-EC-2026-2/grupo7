package Model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Publicacao {
    private final String id;
    private final String autorEmail;
    private final String autorNome;
    private final LocalDateTime dataCriacao;

    private String titulo;
    private String conteudo;
    private LocalDateTime dataAtualizacao;

    public Publicacao(String autorEmail, String autorNome, String titulo, String conteudo) {
        this.id = UUID.randomUUID().toString();
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = dataCriacao;
    }

    // Construtor utilizado para recuperar uma publicação do banco.
    public Publicacao(String id, String autorEmail, String autorNome, String titulo, String conteudo, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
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

    public String getTitulo() {
        return titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Métodos Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para atualizar conteudo.
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
