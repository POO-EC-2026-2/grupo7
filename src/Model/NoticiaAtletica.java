package src.Model;

import java.util.UUID;

// Classe responsável por representar uma notícia relacionada à atlética.
public class NoticiaAtletica {
    // Atributos da classe.
    private final String id;
    private String titulo;
    private String categoria;
    private String conteudo;
    private String data;
    private String autor;

    // Construtor com as informações necessárias para criar uma notícia da atlética.
    public NoticiaAtletica(String titulo, String categoria, String conteudo, String data, String autor) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.categoria = categoria;
        this.conteudo = conteudo;
        this.data = data;
        this.autor = autor;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter do título.
    public String getTitulo() {
        return titulo;
    }

    // Getter da categoria.
    public String getCategoria() {
        return categoria;
    }

    // Getter do conteúdo.
    public String getConteudo() {
        return conteudo;
    }

    // Getter da data.
    public String getData() {
        return data;
    }

    // Getter do autor.
    public String getAutor() {
        return autor;
    }

    // Setter do título.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Setter da categoria.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Setter do conteúdo.
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    // Setter da data.
    public void setData(String data) {
        this.data = data;
    }

    // Setter do autor.
    public void setAutor(String autor) {
        this.autor = autor;
    }
}
