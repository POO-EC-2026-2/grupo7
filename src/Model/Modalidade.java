package Model;

// Biblioteca
import java.util.UUID;

public class Modalidade {
    private final String id;
    private String nome;
    private String categoria;
    private String descricao;

    public Modalidade(String nome, String categoria, String descricao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    // Métodos Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método utilizado para atualizar categoria.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
