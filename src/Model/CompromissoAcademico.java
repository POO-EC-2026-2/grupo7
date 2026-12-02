package Model;

import java.time.LocalDateTime;
import java.util.UUID;

public class CompromissoAcademico {
    public enum Tipo {
        PESSOAL,
        EVENTO_ACADEMICO
    }

    public enum Status {
        NAO_APLICAVEL,
        PENDENTE,
        APROVADO,
        REJEITADO
    }

    public enum Categoria {
        PROVA,
        TRABALHO,
        PRAZO,
        REUNIAO,
        LEMBRETE,
        PALESTRA,
        CONGRESSO,
        SEMINARIO,
        WORKSHOP,
        OUTRO
    }

    private final String id;
    private final String criadorEmail;
    private final String criadorNome;
    private final Tipo tipo;
    private final LocalDateTime dataCriacao;

    private String titulo;
    private String descricao;
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private String local;
    private Categoria categoria;
    private Status status;
    private String aprovadorEmail;
    private LocalDateTime dataAtualizacao;

    public CompromissoAcademico(String criadorEmail, String criadorNome, Tipo tipo, String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        this.id = UUID.randomUUID().toString();

        this.criadorEmail = criadorEmail;
        this.criadorNome = criadorNome;
        this.tipo = tipo;

        this.titulo = titulo;
        this.descricao = descricao;
        this.inicio = inicio;
        this.fim = fim;
        this.local = local;
        this.categoria = categoria;

        this.dataCriacao = LocalDateTime.now();
        this.dataAtualizacao = LocalDateTime.now();

        if (tipo == Tipo.EVENTO_ACADEMICO) {
            this.status = Status.PENDENTE;
        } else {
            this.status = Status.NAO_APLICAVEL;
        }
    }

    // Métodos Getters
    public String getId() {
        return id;
    }

    public String getCriadorEmail() {
        return criadorEmail;
    }

    public String getCriadorNome() {
        return criadorNome;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public String getLocal() {
        return local;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Status getStatus() {
        return status;
    }

    public String getAprovadorEmail() {
        return aprovadorEmail;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Métodos
    public void atualizarDados(String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.inicio = inicio;
        this.fim = fim;
        this.local = local;
        this.categoria = categoria;

        this.dataAtualizacao = LocalDateTime.now();
    }

    public void aprovar(String aprovadorEmail) {
        this.status = Status.APROVADO;
        this.aprovadorEmail = aprovadorEmail;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void rejeitar() {
        this.status = Status.REJEITADO;
        this.aprovadorEmail = null;
        this.dataAtualizacao = LocalDateTime.now();
    }

    public void voltarParaPendente() {
        if (tipo == Tipo.EVENTO_ACADEMICO) {
            this.status = Status.PENDENTE;
            this.aprovadorEmail = null;
            this.dataAtualizacao = LocalDateTime.now();
        }
    }
}
