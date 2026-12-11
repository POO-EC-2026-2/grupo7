package src.Model;

import java.util.UUID;

// Classe responsável por representar uma equipe esportiva ou acadêmica.
public class Equipe {
    // Atributos da classe.
    private final String id;
    private String nome;
    private String modalidade;
    private String descricao;
    private boolean possuiSeletiva;
    private String informacaoSeletiva;

    // Construtor com as informações necessárias para criar uma equipe.
    public Equipe(String nome, String modalidade, String descricao, boolean possuiSeletiva, String informacaoSeletiva) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.modalidade = modalidade;
        this.descricao = descricao;
        this.possuiSeletiva = possuiSeletiva;
        this.informacaoSeletiva = informacaoSeletiva;
    }

    // Getter do id.
    public String getId() {
        return id;
    }

    // Getter do nome.
    public String getNome() {
        return nome;
    }

    // Getter da modalidade.
    public String getModalidade() {
        return modalidade;
    }

    // Getter da descrição.
    public String getDescricao() {
        return descricao;
    }

    // Getter do indicador de seletiva.
    public boolean isPossuiSeletiva() {
        return possuiSeletiva;
    }

    // Getter das informações da seletiva.
    public String getInformacaoSeletiva() {
        return informacaoSeletiva;
    }

    // Setter do nome.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da modalidade.
    public void setModalidade(String modalidade) {
        this.modalidade = modalidade;
    }

    // Setter da descrição.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter do indicador de seletiva.
    public void setPossuiSeletiva(boolean possuiSeletiva) {
        this.possuiSeletiva = possuiSeletiva;
    }

    // Setter das informações da seletiva.
    public void setInformacaoSeletiva(String informacaoSeletiva) {
        this.informacaoSeletiva = informacaoSeletiva;
    }
}
