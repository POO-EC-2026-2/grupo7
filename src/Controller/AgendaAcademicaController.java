package src.Controller;

import src.Model.CompromissoAcademico;
import src.Model.CompromissoAcademico.Categoria;
import src.Model.CompromissoAcademico.Status;
import src.Model.CompromissoAcademico.Tipo;
import src.Model.CompromissoAcademicoDAO;

import java.time.LocalDateTime;
import java.util.List;

// Classe de controle dos compromissos pessoais e das sugestões de eventos da agenda acadêmica.
public class AgendaAcademicaController {
    // Atributos.
    private static final AgendaAcademicaController instancia = new AgendaAcademicaController();
    private final CompromissoAcademicoDAO compromissoDAO = new CompromissoAcademicoDAO();

    // Construtor.
    private AgendaAcademicaController() {
    }

    // Método utilizado para obter a instância única do controlador.
    public static AgendaAcademicaController getInstancia() {
        return instancia;
    }

    // Método CREATE - Cadastra compromissos.
    public CompromissoAcademico cadastrarCompromissoPessoal(String email, String nome, String titulo,
                                                            String descricao, LocalDateTime inicio, LocalDateTime fim,
                                                            String local, Categoria categoria) {
        validarDados(email, nome, titulo, inicio, fim, categoria);

        CompromissoAcademico compromisso = new CompromissoAcademico(email, nome, Tipo.PESSOAL, titulo, descricao, inicio, fim, local, categoria);

        if (!compromissoDAO.salvar(compromisso)) {
            throw new IllegalStateException("Não foi possível salvar o compromisso no banco de dados.");
        }

        return compromisso;
    }

    // Método CREATE - Cadastra sugestões.
    public CompromissoAcademico sugerirEventoAcademico(String email, String nome, String titulo,
                                                       String descricao, LocalDateTime inicio, LocalDateTime fim,
                                                       String local, Categoria categoria) {
        validarDados(email, nome, titulo, inicio, fim, categoria);

        CompromissoAcademico evento = new CompromissoAcademico(email, nome, Tipo.EVENTO_ACADEMICO, titulo, descricao, inicio, fim, local, categoria);

        if (!compromissoDAO.salvar(evento)) {
            throw new IllegalStateException("Não foi possível salvar a sugestão no banco de dados.");
        }

        return evento;
    }

    // Método READ - Consulta e informa compromissos.
    public List<CompromissoAcademico> listarAgendaUsuario(String email) {
        return compromissoDAO.listarAgendaUsuario(email);
    }

    // Método READ - Consulta e informa sugestões pendentes.
    public List<CompromissoAcademico> listarSugestoesPendentes() {
        return compromissoDAO.listarSugestoesPendentes();
    }

    // Método READ - Consulta e informa sugestões do usuário.
    public List<CompromissoAcademico> listarMinhasSugestoes(String email) {
        return compromissoDAO.listarMinhasSugestoes(email);
    }

    // Método READ - Consulta e informa compromissos pelo id.
    public CompromissoAcademico buscarPorId(String id) {
        return compromissoDAO.buscarPorId(id);
    }

    // Método UPDATE - Atualiza compromissos.
    public boolean editar(String id, String email, String titulo, String descricao,
                          LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        CompromissoAcademico compromisso = compromissoDAO.buscarPorId(id);

        if (compromisso == null || !ehCriador(compromisso, email)) {
            return false;
        }

        validarDados(email, compromisso.getCriadorNome(), titulo, inicio, fim, categoria);

        compromisso.atualizarDados(titulo, descricao, inicio, fim, local, categoria);

        if (compromisso.getTipo() == Tipo.EVENTO_ACADEMICO) {
            compromisso.voltarParaPendente();
        }

        return compromissoDAO.atualizar(compromisso);
    }

    // Método UPDATE - Aprova sugestões pendentes.
    public boolean aprovarEvento(String id, String emailAprovador) {
        if (emailAprovador == null || emailAprovador.isBlank()) {
            return false;
        }

        CompromissoAcademico compromisso = compromissoDAO.buscarPorId(id);

        if (compromisso == null || compromisso.getTipo() != Tipo.EVENTO_ACADEMICO || compromisso.getStatus() != Status.PENDENTE) {
            return false;
        }

        return compromissoDAO.atualizarStatus(id, Status.APROVADO, emailAprovador);
    }

    // Método UPDATE - Rejeita sugestões pendentes.
    public boolean rejeitarEvento(String id) {
        CompromissoAcademico compromisso = compromissoDAO.buscarPorId(id);

        if (compromisso == null || compromisso.getTipo() != Tipo.EVENTO_ACADEMICO || compromisso.getStatus() != Status.PENDENTE) {
            return false;
        }

        return compromissoDAO.atualizarStatus(id, Status.REJEITADO, null);
    }

    // Método DELETE - Exclui compromissos.
    public boolean excluir(String id, String email) {
        return compromissoDAO.excluir(id, email);
    }

    // Método auxiliar - Verifica se o email informado corresponde ao criador do compromisso.
    private boolean ehCriador(CompromissoAcademico compromisso, String email) {
        return email != null && compromisso.getCriadorEmail() != null && compromisso.getCriadorEmail().equalsIgnoreCase(email);
    }

    // Método auxiliar - Valida os dados obrigatórios e a ordem cronológica do compromisso.
    private void validarDados(String email, String nome, String titulo, LocalDateTime inicio,
                              LocalDateTime fim, Categoria categoria) {
        if (email == null || email.isBlank() || nome == null || nome.isBlank() || titulo == null || titulo.isBlank() || inicio == null || categoria == null) {
            throw new IllegalArgumentException("Preencha os campos obrigatórios.");
        }

        if (fim != null && fim.isBefore(inicio)) {
            throw new IllegalArgumentException("O término não pode ser anterior ao início.");
        }
    }
}