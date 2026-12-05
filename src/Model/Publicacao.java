package Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe responsável por representar uma publicação criada por um usuário.
public class Publicacao {
    // Atributos da classe.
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

    // Getter do título.
    public String getTitulo() {
        return titulo;
    }

    // Getter do conteúdo.
    public String getConteudo() {
        return conteudo;
    }

    // Getter da data de criação.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Setter do título.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Setter do conteúdo.
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
        this.dataAtualizacao = LocalDateTime.now();
    }
}
