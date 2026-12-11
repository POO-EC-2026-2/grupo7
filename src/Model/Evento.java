package src.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

// Classe de eventos e seus dados principais.
public class Evento {
    // Atributos do evento.
    private final String id;
    private String titulo;
    private String data;
    private String horario;
    private String local;
    private String descricao;
    private Usuario organizador;
    private List<Usuario> participantes;

    // Construtor com informações básicas do evento.
    public Evento(String data, String horario, String local, String descricao) {
        this("Evento", data, horario, local, descricao, null);
    }

    // Construtores com todas as informações do evento.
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

    // Getter do id do evento.
    public String getId() {
        return id;
    }

    // Getter do título do evento.
    public String getTitulo() {
        return titulo;
    }

    // Getter da data do evento.
    public String getData() {
        return data;
    }

    // Getter do horário do evento.
    public String getHorario() {
        return horario;
    }

    // Getter do local do evento.
    public String getLocal() {
        return local;
    }

    // Getter da descrição do evento.
    public String getDescricao() {
        return descricao;
    }

    // Getter do organizador do evento.
    public Usuario getOrganizador() {
        return organizador;
    }

    // Getter dos participantes do evento.
    public List<Usuario> getParticipantes() {
        return new ArrayList<>(participantes);
    }

    // Setter do título do evento.
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Setter da data do evento.
    public void setData(String data) {
        this.data = data;
    }

    // Setter do horário do evento.
    public void setHorario(String horario) {
        this.horario = horario;
    }

    // Setter do local do evento.
    public void setLocal(String local) {
        this.local = local;
    }

    // Setter da descrição do evento.
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Setter do organizador do evento.
    public void setOrganizador(Usuario organizador) {
        this.organizador = organizador;
    }

    // Método para gerenciar os participantes do evento.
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
