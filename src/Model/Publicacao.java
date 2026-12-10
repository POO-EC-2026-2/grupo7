package src.Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe de publicações criadas por um usuário.
public class Publicacao {
    // Atributos da publicação.
    private final String id;
    private final String autorEmail;
    private final String autorNome;
    private final LocalDateTime dataCriacao;

    private String titulo;
    private String conteudo;
    private LocalDateTime dataAtualizacao;

    // Construtor com as informações necessárias para criar uma publicação.
    public Publicacao(String autorEmail, String autorNome, String titulo, String conteudo) {
        this.id = UUID.randomUUID().toString();
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = dataCriacao;
    }

    // Construtor com as informações necessárias para criar uma publicação.
    public Publicacao(String id, String autorEmail, String autorNome, String titulo, String conteudo, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.autorEmail = autorEmail;
        this.autorNome = autorNome;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    // Getter do id da publicação.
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

    // Getter do título da publicação.
    public String getTitulo() {
        return titulo;
    }

    // Getter do conteúdo da publicação.
    public String getConteudo() {
        return conteudo;
    }

    // Getter da data de criação da publicação.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização da publicação.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Setter do título da publicação.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do conteúdo da publicação.
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
