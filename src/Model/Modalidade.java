package src.Model;

import java.util.UUID;

// Classe responsável por representar uma modalidade esportiva.
public class Modalidade {
    // Atributos da classe.
    private final String id;
    private String nome;
    private String categoria;
    private String descricao;

    // Construtor com as informações necessárias para criar uma modalidade.
    public Modalidade(String nome, String categoria, String descricao) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter do nome.
    public String getNome() {
        return nome;
    }

    // Getter da categoria.
    public String getCategoria() {
        return categoria;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Setter do nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da categoria.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
