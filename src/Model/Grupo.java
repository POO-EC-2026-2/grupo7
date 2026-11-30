package Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Classe de grupos universitários e seus participantes.
public class Grupo {
    // Identificador único do grupo.
    private final String id;

    // Informações do grupo.
    private String nome;
    private String descricao;

    // Criador e lista de participantes.
    private final Usuario criador;
    private final List<Usuario> participantes;

    // Construtor com nome e descrição.
    public Grupo(String nome, String descricao) {
        this(nome, descricao, null);
    }

    // Construtor com nome, descrição e criador.
    public Grupo(String nome, String descricao, Usuario criador) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.descricao = descricao;
        this.criador = criador;
        this.participantes = new ArrayList<>();
    }

    // Construtor para reconstruir grupo com ID existente do banco.
    public Grupo(String id, String nome, String descricao, Usuario criador) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.criador = criador;
        this.participantes = new ArrayList<>();
    }

    // Getter do id do grupo.
    public String getId() {
        return id;
    }

    // Getter do nome do grupo.
    public String getNome() {
        return nome;
    }

    // Getter da descrição do grupo.
    public String getDescricao() {
        return descricao;
    }

    // Getter do criador do grupo.
    public Usuario getCriador() {
        return criador;
    }

    // Getter dos participantes do grupo.
    public List<Usuario> getParticipantes() {
        return new ArrayList<>(participantes);
    }

    // Setter do nome do grupo.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter da descrição do grupo.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método para gerenciar os participantes do grupo.
    public void adicionarParticipante(Usuario usuario) {
        if (usuario != null && !participantes.contains(usuario)) {
            participantes.add(usuario);
        }
    }

    // Método utilizado para remover remover participante.
    public void removerParticipante(Usuario usuario) {
        participantes.remove(usuario);
    }
}
