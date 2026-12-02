package Model;

public class Campus {
    // Identificação do campus
    private String id;

    // Informações do campus
    private String universidade;
    private String nome;
    private String descricao;

    // Caminho da imagem do mapa do campus
    private String caminhoImagem;

    // Construtor com as informações do campus
    public Campus(String id, String universidade, String nome, String descricao, String caminhoImagem) {
        this.id = id;
        this.universidade = universidade;
        this.nome = nome;
        this.descricao = descricao;
        this.caminhoImagem = caminhoImagem;
    }

    public String getId() {
        return id;
    }

    public String getUniversidade() {
        return universidade;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public void setId(String id) {
        this.id = id;
    }

    // Método utilizado para atualizar universidade.
    public void setUniversidade(String universidade) {
        this.universidade = universidade;
    }

    // Método utilizado para atualizar nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método utilizado para atualizar caminho imagem.
    public void setCaminhoImagem(String caminhoImagem) {
        this.caminhoImagem = caminhoImagem;
    }
}
