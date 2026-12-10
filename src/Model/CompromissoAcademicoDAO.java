package src.Model;

// Imports de CompromissoAcademico.
import src.Model.CompromissoAcademico.Categoria;
import src.Model.CompromissoAcademico.Status;
import src.Model.CompromissoAcademico.Tipo;

// Conexão ativa com o banco de dados.
import java.sql.Connection;
// Execução de comandos SQL parametrizados.
import java.sql.PreparedStatement;
// Representação do conjunto de resultados de uma consulta SQL.
import java.sql.ResultSet;
// Exceção relacionada a operações de banco de dados.
import java.sql.SQLException;
// Implementação de uma lista dinâmica.
import java.util.ArrayList;
// Coleção ordenada de elementos.
import java.util.List;
// Representação de data e horário em operações com bancos de dados SQL.
import java.sql.Timestamp;
// Representação de data e horário, sem armazenar informações de fuso horário.
import java.time.LocalDateTime;

// Classe que executa as operações SQL relacionadas à agenda.
public class CompromissoAcademicoDAO {
    // Método CREATE - Cadastra um compromisso pessoal ou uma sugestão de evento acadêmico.
    public boolean salvar(CompromissoAcademico compromisso) {
        if (compromisso == null) {
            return false;
        }

        String sql = "INSERT INTO compromisso_academico "
                + "(id, criador_email, criador_nome, tipo, titulo, descricao, inicio, fim, local, categoria, status, "
                + "aprovador_email, data_criacao, data_atualizacao) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            preencherStatement(stmt, compromisso);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar compromisso acadêmico:");
            e.printStackTrace();
            return false;
        }
    }

    // Método READ - Informa todos os compromissos cadastrados.
    public List<CompromissoAcademico> listarTodos() {
        List<CompromissoAcademico> resultado = new ArrayList<>();
        String sql = "SELECT * FROM compromisso_academico ORDER BY inicio";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                resultado.add(mapearCompromisso(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar compromissos:");
            e.printStackTrace();
        }
        return resultado;
    }

    // Método READ - Informa um compromisso pelo seu id.
    public CompromissoAcademico buscarPorId(String id) {
        if (id == null) {
            return null;
        }

        String sql = "SELECT * FROM compromisso_academico WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapearCompromisso(rs) : null;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar compromisso:");
            e.printStackTrace();
            return null;
        }
    }

    // Método READ - Informa os compromissos pessoais do usuário e os eventos acadêmicos aprovados.
    public List<CompromissoAcademico> listarAgendaUsuario(String email) {
        List<CompromissoAcademico> resultado = new ArrayList<>();
        if (email == null || email.isBlank()) {
            return resultado;
        }

        String sql = "SELECT * FROM compromisso_academico "
                + "WHERE (tipo = 'PESSOAL' AND criador_email = ? COLLATE NOCASE) "
                + "OR (tipo = 'EVENTO_ACADEMICO' AND status = 'APROVADO') "
                + "ORDER BY inicio";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, email);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapearCompromisso(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar agenda do usuário:");
            e.printStackTrace();
        }
        return resultado;
    }

    // Método READ - Informa as sugestões de eventos acadêmicos que aguardam aprovação.
    public List<CompromissoAcademico> listarSugestoesPendentes() {
        return listarPorConsulta("SELECT * FROM compromisso_academico "
                + "WHERE tipo = 'EVENTO_ACADEMICO' AND status = 'PENDENTE' ORDER BY data_criacao ASC", null);
    }

    // Método READ - Informa as sugestões de eventos acadêmicos criadas por determinado usuário.
    public List<CompromissoAcademico> listarMinhasSugestoes(String email) {
        if (email == null || email.isBlank()) {
            return new ArrayList<>();
        }
        return listarPorConsulta("SELECT * FROM compromisso_academico "
                + "WHERE tipo = 'EVENTO_ACADEMICO' AND criador_email = ? COLLATE NOCASE ORDER BY data_criacao DESC", email);
    }

    // Método READ privado - Executa uma consulta e converte os registros encontrados em compromissos.
    private List<CompromissoAcademico> listarPorConsulta(String sql, String parametro) {
        List<CompromissoAcademico> resultado = new ArrayList<>();
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            if (parametro != null) stmt.setString(1, parametro);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapearCompromisso(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar sugestões acadêmicas:");
            e.printStackTrace();
        }
        return resultado;
    }

    // Método UPDATE - Atualiza compromissos.
    public boolean atualizar(CompromissoAcademico compromisso) {
        if (compromisso == null) {
            return false;
        }

        String sql = "UPDATE compromisso_academico SET titulo = ?, descricao = ?, inicio = ?, fim = ?, "
                + "local = ?, categoria = ?, status = ?, aprovador_email = ?, data_atualizacao = ? WHERE id = ?";

        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, compromisso.getTitulo());
            stmt.setString(2, compromisso.getDescricao());
            stmt.setString(3, compromisso.getInicio().toString());
            stmt.setString(4, compromisso.getFim() == null ? null : compromisso.getFim().toString());
            stmt.setString(5, compromisso.getLocal());
            stmt.setString(6, compromisso.getCategoria().name());
            stmt.setString(7, compromisso.getStatus().name());
            stmt.setString(8, compromisso.getAprovadorEmail());
            stmt.setString(9, compromisso.getDataAtualizacao().toString());
            stmt.setString(10, compromisso.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar compromisso:");
            e.printStackTrace();
            return false;
        }
    }

    // Método UPDATE - Atualiza status de sugestões.
    public boolean atualizarStatus(String id, Status status, String aprovadorEmail) {
        if (id == null || status == null) {
            return false;
        }
        String sql = "UPDATE compromisso_academico SET status = ?, aprovador_email = ?, data_atualizacao = ? "
                + "WHERE id = ? AND tipo = 'EVENTO_ACADEMICO' AND status = 'PENDENTE'";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, status.name());
            stmt.setString(2, aprovadorEmail);
            stmt.setString(3, LocalDateTime.now().toString());
            stmt.setString(4, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar status da sugestão:");
            e.printStackTrace();
            return false;
        }
    }

    // Método DELETE - Exclui compromissos.
    public boolean excluir(String id, String email) {
        if (id == null || email == null || email.isBlank()) {
            return false;
        }
        String sql = "DELETE FROM compromisso_academico WHERE id = ? AND criador_email = ? COLLATE NOCASE";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.setString(2, email);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir compromisso:");
            e.printStackTrace();
            return false;
        }
    }

    // Método que associa os dados do compromisso aos parâmetros do comando SQL.
    private void preencherStatement(PreparedStatement stmt, CompromissoAcademico c) throws SQLException {
        stmt.setString(1, c.getId());
        stmt.setString(2, c.getCriadorEmail());
        stmt.setString(3, c.getCriadorNome());
        stmt.setString(4, c.getTipo().name());
        stmt.setString(5, c.getTitulo());
        stmt.setString(6, c.getDescricao());
        stmt.setString(7, c.getInicio().toString());
        stmt.setString(8, c.getFim() == null ? null : c.getFim().toString());
        stmt.setString(9, c.getLocal());
        stmt.setString(10, c.getCategoria().name());
        stmt.setString(11, c.getStatus().name());
        stmt.setString(12, c.getAprovadorEmail());
        stmt.setString(13, c.getDataCriacao().toString());
        stmt.setString(14, c.getDataAtualizacao().toString());
    }

    // Método que converte um registro do banco de dados em objeto CompromissoAcademico.
    private CompromissoAcademico mapearCompromisso(ResultSet rs) throws SQLException {
        return new CompromissoAcademico(
                rs.getString("id"),
                rs.getString("criador_email"),
                rs.getString("criador_nome"),
                Tipo.valueOf(rs.getString("tipo")),
                rs.getString("titulo"),
                rs.getString("descricao"),
                LocalDateTime.parse(rs.getString("inicio")),
                rs.getString("fim") == null ? null : LocalDateTime.parse(rs.getString("fim")),
                rs.getString("local"),
                Categoria.valueOf(rs.getString("categoria")),
                Status.valueOf(rs.getString("status")),
                rs.getString("aprovador_email"),
                LocalDateTime.parse(rs.getString("data_criacao")),
                LocalDateTime.parse(rs.getString("data_atualizacao"))
        );
    }
}