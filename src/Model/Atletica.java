package src.Model;

// Classe da entidade atlética.
public class Atletica {
    // Atributos da atlética.
    private String nome;
    private String descricao;

    // Construtor com as informações da atlética.
    public Atletica(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    // Getter do nome da atlética.
    public String getNome() {
        return nome;
    }

    // Getter da descrição da atlética.
    public String getDescricao() {
        return descricao;
    }

    // Setter do nome da atlética.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da descrição da atlética.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
