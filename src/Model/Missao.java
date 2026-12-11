package src.Model;

// Classe de missões vinculada a um campus e a um ponto de interesse.
public class Missao {
    // Atributos da missão.
    private String id;
    private String campusId;
    private String pontoInteresseId;

    private String titulo;
    private String descricao;
    private int recompensa;

    // Construtor com as informações necessárias para criar uma missão.
    public Missao(String id, String campusId, String pontoInteresseId, String titulo, String descricao, int recompensa) {
        this.id = id;
        this.campusId = campusId;
        this.pontoInteresseId = pontoInteresseId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.recompensa = recompensa;
    }

    // Getter do id da missão.
    public String getId() {
        return id;
    }

    // Getter do id do campus.
    public String getCampusId() {
        return campusId;
    }

    // Getter do id do ponto de interesse.
    public String getPontoInteresseId() {
        return pontoInteresseId;
    }

    // Getter do título da missão.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição da missão.
    public String getDescricao() {
        return descricao;
    }

    // Getter da recompensa da missão.
    public int getRecompensa() {
        return recompensa;
    }

    // Setter do id da missão.
    public void setId(String id) {
        this.id = id;
    }

    // Setter do id do campus.
    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    // Setter do id do ponto de interesse.
    public void setPontoInteresseId(String pontoInteresseId) {
        this.pontoInteresseId = pontoInteresseId;
    }

    // Setter do título da missão.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Setter da descrição da missão.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter da recompensa da missão.
    public void setRecompensa(int recompensa) {
        this.recompensa = recompensa;
    }
}