package Model;

// Biblioteca
import java.util.UUID;

public class NoticiaAtletica {
    private final String id;
    private String titulo;
    private String categoria;
    private String conteudo;
    private String data;
    private String autor;

    public NoticiaAtletica(String titulo, String categoria, String conteudo, String data, String autor) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.categoria = categoria;
        this.conteudo = conteudo;
        this.data = data;
        this.autor = autor;
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getConteudo() {
        return conteudo;
    }

    public String getData() {
        return data;
    }

    public String getAutor() {
        return autor;
    }

    // Métodos Setters
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Método utilizado para atualizar categoria.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Método utilizado para atualizar conteudo.
    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    // Método utilizado para atualizar data.
    public void setData(String data) {
        this.data = data;
    }

    // Método utilizado para atualizar autor.
    public void setAutor(String autor) {
        this.autor = autor;
    }
}
