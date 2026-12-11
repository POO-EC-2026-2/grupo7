package src.Model;

// Classe responsável por representar um campus universitário e suas informações.
public class Campus {
    // Atributos da classe.
    private String id;

    private String universidade;
    private String nome;
    private String descricao;

    private String caminhoImagem;

    // Construtor com as informações necessárias para criar um campus.
    public Campus(String id, String universidade, String nome, String descricao, String caminhoImagem) {
        this.id = id;
        this.universidade = universidade;
        this.nome = nome;
        this.descricao = descricao;
        this.caminhoImagem = caminhoImagem;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter da universidade.
    public String getUniversidade() {
        return universidade;
    }

    // Getter do nome.
    public String getNome() {
        return nome;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter do caminho da imagem.
    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    // Setter do id.
    public void setId(String id) {
        this.id = id;
    }

    // Setter da universidade.
    public void setUniversidade(String universidade) {
        this.universidade = universidade;
    }

    // Setter do nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter do caminho da imagem.
    public void setCaminhoImagem(String caminhoImagem) {
        this.caminhoImagem = caminhoImagem;
    }
}
