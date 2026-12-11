package src.Model;

import java.time.LocalDateTime;
import java.util.UUID;

// Classe de compromissos pessoais e eventos acadêmicos.
public class CompromissoAcademico {
    // Tipos de compromisso disponíveis.
    public enum Tipo {
        PESSOAL,
        EVENTO_ACADEMICO
    }

    // Status disponíveis para o compromisso.
    public enum Status {
        NAO_APLICAVEL,
        PENDENTE,
        APROVADO,
        REJEITADO
    }

    // Categorias de compromisso disponíveis.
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

    // Atributos do compromisso.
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

    // Construtor com as informações necessárias para criar um compromisso acadêmico.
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

    // Construtor utilizado pelo DAO para reconstruir um compromisso salvo no banco.
    public CompromissoAcademico(String id, String criadorEmail, String criadorNome, Tipo tipo,
                                String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim,
                                String local, Categoria categoria, Status status, String aprovadorEmail,
                                LocalDateTime dataCriacao, LocalDateTime dataAtualizacao) {
        this.id = id;
        this.criadorEmail = criadorEmail;
        this.criadorNome = criadorNome;
        this.tipo = tipo;
        this.titulo = titulo;
        this.descricao = descricao;
        this.inicio = inicio;
        this.fim = fim;
        this.local = local;
        this.categoria = categoria;
        this.status = status;
        this.aprovadorEmail = aprovadorEmail;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    // Getter do id do compromisso.
    public String getId() {
        return id;
    }

    // Getter do email do criador.
    public String getCriadorEmail() {
        return criadorEmail;
    }

    // Getter do nome do criador.
    public String getCriadorNome() {
        return criadorNome;
    }

    // Getter do tipo do compromisso.
    public Tipo getTipo() {
        return tipo;
    }

    // Getter do título do compromisso.
    public String getTitulo() {
        return titulo;
    }

    // Getter da descrição do compromisso.
    public String getDescricao() {
        return descricao;
    }

    // Getter da data e horário de início do compromisso.
    public LocalDateTime getInicio() {
        return inicio;
    }

    // Getter da data e horário de término do compromisso.
    public LocalDateTime getFim() {
        return fim;
    }

    // Getter do local do compromisso.
    public String getLocal() {
        return local;
    }

    // Getter da categoria do compromisso.
    public Categoria getCategoria() {
        return categoria;
    }

    // Getter do status do compromisso.
    public Status getStatus() {
        return status;
    }

    // Getter do email do aprovador.
    public String getAprovadorEmail() {
        return aprovadorEmail;
    }

    // Getter da data de criação do compromisso.
    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    // Getter da data de atualização do compromisso.
    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    // Método utilizado para atualizar as informações do compromisso.
    public void atualizarDados(String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.inicio = inicio;
        this.fim = fim;
        this.local = local;
        this.categoria = categoria;

        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para aprovar o compromisso acadêmico e registrar o responsável pela aprovação.
    public void aprovar(String aprovadorEmail) {
        this.status = Status.APROVADO;
        this.aprovadorEmail = aprovadorEmail;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para rejeitar o compromisso acadêmico.
    public void rejeitar() {
        this.status = Status.REJEITADO;
        this.aprovadorEmail = null;
        this.dataAtualizacao = LocalDateTime.now();
    }

    // Método utilizado para retornar o compromisso acadêmico ao status pendente.
    public void voltarParaPendente() {
        if (tipo == Tipo.EVENTO_ACADEMICO) {
            this.status = Status.PENDENTE;
            this.aprovadorEmail = null;
            this.dataAtualizacao = LocalDateTime.now();
        }
    }
}