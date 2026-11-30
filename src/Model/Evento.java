package Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/** Representa um evento e seus dados principais. */
public class Evento {
    // Atributos do evento
    private final String id;
    private String titulo;
    private String data;
    private String horario;
    private String local;
    private String descricao;
    private Usuario organizador;
    private List<Usuario> participantes;

    // Construtor com informações básicas do evento
    public Evento(String data, String horario, String local, String descricao) {
        this("Evento", data, horario, local, descricao, null);
    }

    // Construtores com todas as informações do evento
    public Evento(String titulo, String data, String horario, String local, String descricao, Usuario organizador) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.descricao = descricao;
        this.organizador = organizador;
        this.participantes = new ArrayList<>();
    }

    public Evento(String id, String titulo, String data, String horario, String local, String descricao, Usuario organizador) {
        this.id = id;
        this.titulo = titulo;
        this.data = data;
        this.horario = horario;
        this.local = local;
        this.descricao = descricao;
        this.organizador = organizador;
        this.participantes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }

    public String getLocal() {
        return local;
    }

    public String getDescricao() {
        return descricao;
    }

    public Usuario getOrganizador() {
        return organizador;
    }

    public List<Usuario> getParticipantes() {
        return new ArrayList<>(participantes);
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Método utilizado para atualizar data.
    public void setData(String data) {
        this.data = data;
    }

    // Método utilizado para atualizar horario.
    public void setHorario(String horario) {
        this.horario = horario;
    }

    // Método utilizado para atualizar local.
    public void setLocal(String local) {
        this.local = local;
    }

    // Método utilizado para atualizar descricao.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Método utilizado para atualizar organizador.
    public void setOrganizador(Usuario organizador) {
        this.organizador = organizador;
    }

    // Métodos para gerenciar os participantes do evento
    // A lista é alterada por métodos próprios, mantendo o controle dentro da classe.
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
