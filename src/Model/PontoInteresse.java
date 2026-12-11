package src.Model;

// Classe responsável por representar um ponto de interesse localizado em um campus.
public class PontoInteresse {
    // Atributos da classe.
    private String id;
    private String campusId;

    private String nome;
    private String descricao;
    private String categoria;
    private String icone;

    private double posX;
    private double posY;

    // Construtor com as informações necessárias para criar um ponto de interesse.
    public PontoInteresse(String id, String campusId, String nome, String descricao, String categoria, String icone, double posX, double posY) {
        this.id = id;
        this.campusId = campusId;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.icone = icone;
        this.posX = posX;
        this.posY = posY;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter do id do campus.
    public String getCampusId() {
        return campusId;
    }

    // Getter do nome.
    public String getNome() {
        return nome;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter da categoria.
    public String getCategoria() {
        return categoria;
    }

    // Getter do ícone.
    public String getIcone() {
        return icone;
    }

    // Getter da posição X.
    public double getPosX() {
        return posX;
    }

    // Getter da posição Y.
    public double getPosY() {
        return posY;
    }

    // Setter do id.
    public void setId(String id) {
        this.id = id;
    }

    // Setter do id do campus.
    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    // Setter do nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter da categoria.
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Setter do ícone.
    public void setIcone(String icone) {
        this.icone = icone;
    }

    // Setter da posição X.
    public void setPosX(double posX) {
        this.posX = posX;
    }

    // Setter da posição Y.
    public void setPosY(double posY) {
        this.posY = posY;
    }
}
