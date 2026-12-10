package src.Model;

// Conexão ativa com o banco de dados.
import java.sql.Connection;
// Execução de comandos SQL parametrizados.
import java.sql.PreparedStatement;
// Representação do conjunto de resultados de uma consulta SQL.
import java.sql.ResultSet;
// Exceção relacionada a operações de banco de dados.
import java.sql.SQLException;
// Representação de data e horário, sem armazenar informações de fuso horário.
import java.time.LocalDateTime;
// Implementação de uma lista dinâmica.
import java.util.ArrayList;
// Coleção ordenada de elementos.
import java.util.List;

// Classe que executa as operações SQL de monitorias acadêmicas.
public class MonitoriaDAO {
    // Método CREATE - Cadastra monitorias.
    public boolean salvar(Monitoria monitoria) {
        if (monitoria == null) {
            return false;
        }
        String sql = "INSERT INTO monitoria (id, autor_email, autor_nome, disciplina, titulo, descricao, modalidade, local_ou_link, data_criacao, data_atualizacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            preencherStatement(stmt, monitoria, true);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar monitoria: " + e.getMessage());
            return false;
        }
    }

    // Método READ - Informa todas as monitorias cadastradas.
    public List<Monitoria> listarTodas() {
        List<Monitoria> resultado = new ArrayList<>();
        String sql = "SELECT * FROM monitoria ORDER BY data_criacao DESC";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar monitorias: " + e.getMessage());
        }
        return resultado;
    }

    // Método READ - Informa uma monitoria pelo seu id.
    public Monitoria buscarPorId(String id) {
        if (id == null) {
            return null;
        }
        String sql = "SELECT * FROM monitoria WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar monitoria: " + e.getMessage());
            return null;
        }
    }

    // Método UPDATE - Atualiza monitorias.
    public boolean atualizar(Monitoria monitoria) {
        if (monitoria == null) {
            return false;
        }
        String sql = "UPDATE monitoria SET disciplina=?, titulo=?, descricao=?, modalidade=?, local_ou_link=?, data_atualizacao=? WHERE id=? AND autor_email=?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, monitoria.getDisciplina());
            stmt.setString(2, monitoria.getTitulo());
            stmt.setString(3, monitoria.getDescricao());
            stmt.setString(4, monitoria.getModalidade());
            stmt.setString(5, monitoria.getLocalOuLink());
            stmt.setString(6, monitoria.getDataAtualizacao().toString());
            stmt.setString(7, monitoria.getId());
            stmt.setString(8, monitoria.getAutorEmail());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar monitoria: " + e.getMessage());
            return false;
        }
    }

    // Método DELETE - Exclui monitorias.
    public boolean excluir(String id, String autorEmail) {
        if (id == null || autorEmail == null) {
            return false;
        }
        String sql = "DELETE FROM monitoria WHERE id=? AND autor_email=?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.setString(2, autorEmail);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir monitoria: " + e.getMessage());
            return false;
        }
    }

    // Método que associa os dados da monitoria aos parâmetros do comando SQL.
    private void preencherStatement(PreparedStatement stmt, Monitoria m, boolean incluirId) throws SQLException {
        stmt.setString(1, m.getId());
        stmt.setString(2, m.getAutorEmail());
        stmt.setString(3, m.getAutorNome());
        stmt.setString(4, m.getDisciplina());
        stmt.setString(5, m.getTitulo());
        stmt.setString(6, m.getDescricao());
        stmt.setString(7, m.getModalidade());
        stmt.setString(8, m.getLocalOuLink());
        stmt.setString(9, m.getDataCriacao().toString());
        stmt.setString(10, m.getDataAtualizacao().toString());
    }

    // Método que converte um registro do banco de dados em objeto Monitoria.
    private Monitoria mapear(ResultSet rs) throws SQLException {
        return new Monitoria(rs.getString("id"), rs.getString("autor_email"), rs.getString("autor_nome"),
                rs.getString("disciplina"), rs.getString("titulo"), rs.getString("descricao"),
                rs.getString("modalidade"), rs.getString("local_ou_link"),
                LocalDateTime.parse(rs.getString("data_criacao")), LocalDateTime.parse(rs.getString("data_atualizacao")));
    }
}