package Controller;

import Model.CompromissoAcademico;
import Model.CompromissoAcademico.Categoria;
import Model.CompromissoAcademico.Status;
import Model.CompromissoAcademico.Tipo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AgendaAcademicaController {
    // Compartilha os dados em memória entre as telas durante a execução.
    private static final AgendaAcademicaController instancia = new AgendaAcademicaController();

    private final List<CompromissoAcademico> compromissos = new ArrayList<>();

    private AgendaAcademicaController() {
    }

    public static AgendaAcademicaController getInstancia() {
        return instancia;
    }

    // ==========================================
    // CADASTRO DE COMPROMISSO PESSOAL
    // ==========================================

    public CompromissoAcademico cadastrarCompromissoPessoal(String email, String nome, String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        validarDados(email, nome, titulo, inicio, fim, categoria);

        CompromissoAcademico compromisso = new CompromissoAcademico(email, nome, Tipo.PESSOAL, titulo, descricao, inicio, fim, local, categoria);

        compromissos.add(compromisso);

        return compromisso;
    }

    // ==========================================
    // SUGESTÃO DE EVENTO ACADÊMICO
    // ==========================================

    public CompromissoAcademico sugerirEventoAcademico(String email, String nome, String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        validarDados(email, nome, titulo, inicio, fim, categoria);

        CompromissoAcademico evento = new CompromissoAcademico(email, nome, Tipo.EVENTO_ACADEMICO, titulo, descricao, inicio, fim, local, categoria);

        compromissos.add(evento);

        return evento;
    }

    // ==========================================
    // CONSULTAS
    // ==========================================

    // Compromissos pessoais do usuário e eventos acadêmicos aprovados.
    public List<CompromissoAcademico> listarAgendaUsuario(String email) {
        List<CompromissoAcademico> resultado = new ArrayList<>();

        for (CompromissoAcademico c : compromissos) {
            boolean compromissoPessoal = c.getTipo() == Tipo.PESSOAL && c.getCriadorEmail().equalsIgnoreCase(email);

            boolean eventoPublico = c.getTipo() == Tipo.EVENTO_ACADEMICO && c.getStatus() == Status.APROVADO;

            if (compromissoPessoal || eventoPublico) {
                resultado.add(c);
            }
        }

        // Organiza os compromissos pelo horário de início.
        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(j).getInicio().isBefore(resultado.get(i).getInicio())) {
                    CompromissoAcademico temporario = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temporario);
                }
            }
        }

        return resultado;
    }

    // Sugestões que aguardam aprovação.
    public List<CompromissoAcademico> listarSugestoesPendentes() {
        List<CompromissoAcademico> resultado = new ArrayList<>();

        for (CompromissoAcademico c : compromissos) {
            if (c.getTipo() == Tipo.EVENTO_ACADEMICO && c.getStatus() == Status.PENDENTE) {

                resultado.add(c);
            }
        }

        // Mantém as sugestões mais antigas primeiro.
        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(j).getDataCriacao().isBefore(resultado.get(i).getDataCriacao())) {
                    CompromissoAcademico temporario = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temporario);
                }
            }
        }

        return resultado;
    }

    // Sugestões feitas pelo próprio usuário.
    public List<CompromissoAcademico> listarMinhasSugestoes(String email) {
        List<CompromissoAcademico> resultado = new ArrayList<>();

        for (CompromissoAcademico c : compromissos) {
            if (c.getTipo() == Tipo.EVENTO_ACADEMICO && c.getCriadorEmail().equalsIgnoreCase(email)) {

                resultado.add(c);
            }
        }

        // Mostra primeiro as sugestões mais recentes do usuário.
        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(j).getDataCriacao().isAfter(resultado.get(i).getDataCriacao())) {
                    CompromissoAcademico temporario = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temporario);
                }
            }
        }

        return resultado;
    }

    public CompromissoAcademico buscarPorId(String id) {
        for (CompromissoAcademico c : compromissos) {
            if (c.getId().equals(id)) {
                return c;
            }
        }

        return null;
    }

    // ==========================================
    // EDIÇÃO
    // ==========================================

    public boolean editar(String id, String email, String titulo, String descricao, LocalDateTime inicio, LocalDateTime fim, String local, Categoria categoria) {
        CompromissoAcademico c = buscarPorId(id);

        if (c == null || !ehCriador(c, email)) {
            return false;
        }

        validarDados(email, c.getCriadorNome(), titulo, inicio, fim, categoria);

        c.atualizarDados(titulo, descricao, inicio, fim, local, categoria);

        // Evento público editado precisa ser aprovado novamente.
        if (c.getTipo() == Tipo.EVENTO_ACADEMICO) {
            c.voltarParaPendente();
        }

        return true;
    }

    // ==========================================
    // APROVAÇÃO E REJEIÇÃO
    // ==========================================

    public boolean aprovarEvento(String id, String emailAprovador) {
        CompromissoAcademico c = buscarPorId(id);

        if (c == null || c.getTipo() != Tipo.EVENTO_ACADEMICO || c.getStatus() != Status.PENDENTE) {

            return false;
        }

        if (emailAprovador == null || emailAprovador.isBlank()) {
            return false;
        }

        c.aprovar(emailAprovador);

        return true;
    }

    public boolean rejeitarEvento(String id) {
        CompromissoAcademico c = buscarPorId(id);

        if (c == null || c.getTipo() != Tipo.EVENTO_ACADEMICO || c.getStatus() != Status.PENDENTE) {

            return false;
        }

        c.rejeitar();

        return true;
    }

    // ==========================================
    // EXCLUSÃO
    // ==========================================

    // Método utilizado para remover excluir.
    public boolean excluir(String id, String email) {
        CompromissoAcademico c = buscarPorId(id);

        if (c == null || !ehCriador(c, email)) {
            return false;
        }

        return compromissos.remove(c);
    }

    // ==========================================
    // VALIDAÇÕES
    // ==========================================

    private boolean ehCriador(CompromissoAcademico c, String email) {
        return email != null && c.getCriadorEmail().equalsIgnoreCase(email);
    }

    // Método utilizado para verificar validar dados.
    private void validarDados(String email, String nome, String titulo, LocalDateTime inicio, LocalDateTime fim, Categoria categoria) {
        if (email == null || email.isBlank() || nome == null || nome.isBlank() || titulo == null || titulo.isBlank() || inicio == null || categoria == null) {
            throw new IllegalArgumentException("Preencha os campos obrigatórios.");
        }

        if (fim != null && fim.isBefore(inicio)) {
            throw new IllegalArgumentException("O término não pode ser anterior ao início.");
        }
    }
}
