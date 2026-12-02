package Model;

// Biblioteca
import java.util.UUID;

public class Equipe {
    private final String id;
    private String nome;
    private String modalidade;
    private String descricao;
    private boolean possuiSeletiva;
    private String informacaoSeletiva;

    public Equipe(String nome, String modalidade, String descricao, boolean possuiSeletiva, String informacaoSeletiva) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.modalidade = modalidade;
        this.descricao = descricao;
        this.possuiSeletiva = possuiSeletiva;
        this.informacaoSeletiva = informacaoSeletiva;
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getModalidade() {
        return modalidade;
    }

    public String getDescricao() {
        return descricao;
    }

    // Método utilizado para verificar possui seletiva.
    public boolean isPossuiSeletiva() {
        return possuiSeletiva;
    }

    public String getInformacaoSeletiva() {
        return informacaoSeletiva;
    }

    // Métodos Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método utilizado para atualizar modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método utilizado para atualizar possui seletiva.
    public void setPossuiSeletiva(boolean possuiSeletiva) {
        this.possuiSeletiva = possuiSeletiva;
    }

    // Método utilizado para atualizar informacao seletiva.
    public void setInformacaoSeletiva(String informacaoSeletiva) {
        this.informacaoSeletiva = informacaoSeletiva;
    }
}
