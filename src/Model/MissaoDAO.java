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

// Classe que executa as operações SQL de missões e conclusões dos usuários.
public class MissaoDAO {
    // Método CREATE - Cadastra missões.
    public boolean salvar(Missao missao) {
        if (missao == null) {
            return false;
        }
        String sql = "INSERT INTO missao (id, campus_id, ponto_interesse_id, titulo, descricao, recompensa) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, missao.getId());
            stmt.setString(2, missao.getCampusId());
            stmt.setString(3, missao.getPontoInteresseId());
            stmt.setString(4, missao.getTitulo());
            stmt.setString(5, missao.getDescricao());
            stmt.setInt(6, missao.getRecompensa());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao salvar missão:");
            e.printStackTrace();
            return false;
        }
    }

    // Método READ - Informa todas as missões cadastradas.
    public ArrayList<Missao> listarTodas() {
        return listarPorCampus(null);
    }

    // Método READ - Informa missões de um campus.
    public ArrayList<Missao> listarPorCampus(String campusId) {
        ArrayList<Missao> resultado = new ArrayList<>();
        String sql = campusId == null
                ? "SELECT * FROM missao ORDER BY titulo COLLATE NOCASE"
                : "SELECT * FROM missao WHERE campus_id = ? ORDER BY titulo COLLATE NOCASE";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            if (campusId != null) stmt.setString(1, campusId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    resultado.add(mapearMissao(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar missões:");
            e.printStackTrace();
        }
        return resultado;
    }

    // Método READ - Informa uma missão pelo seu id.
    public Missao buscarPorId(String id) {
        if (id == null) {
            return null;
        }
        String sql = "SELECT * FROM missao WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapearMissao(rs) : null;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao buscar missão:");
            e.printStackTrace();
            return null;
        }
    }

    // Método UPDATE - Atualiza missões.
    public boolean atualizar(Missao missao) {
        if (missao == null) {
            return false;
        }
        String sql = "UPDATE missao SET campus_id = ?, ponto_interesse_id = ?, titulo = ?, descricao = ?, recompensa = ? WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, missao.getCampusId());
            stmt.setString(2, missao.getPontoInteresseId());
            stmt.setString(3, missao.getTitulo());
            stmt.setString(4, missao.getDescricao());
            stmt.setInt(5, missao.getRecompensa());
            stmt.setString(6, missao.getId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar missão:");
            e.printStackTrace();
            return false;
        }
    }

    // Método DELETE - Exclui missões.
    public boolean excluir(String id) {
        if (id == null) {
            return false;
        }
        String sql = "DELETE FROM missao WHERE id = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erro ao excluir missão:");
            e.printStackTrace();
            return false;
        }
    }

    // Método CREATE - Cadastra a conclusão de uma missão por um usuário.
    public boolean concluir(String missaoId, String usuarioEmail) {
        if (missaoId == null || usuarioEmail == null || usuarioEmail.isBlank()) {
            return false;
        }
        String sql = "INSERT INTO missao_concluida (missao_id, usuario_email, data_conclusao) VALUES (?, ?, ?)";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, missaoId);
            stmt.setString(2, usuarioEmail);
            stmt.setString(3, LocalDateTime.now().toString());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            // A chave primária composta impede pontuação duplicada para a mesma missão.
            return false;
        }
    }

    // Método READ - Informa se determinado usuário já concluiu uma missão.
    public boolean foiConcluida(String missaoId, String usuarioEmail) {
        if (missaoId == null || usuarioEmail == null) {
            return false;
        }
        String sql = "SELECT 1 FROM missao_concluida WHERE missao_id = ? AND usuario_email = ? LIMIT 1";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, missaoId);
            stmt.setString(2, usuarioEmail);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            System.out.println("Erro ao consultar conclusão de missão:");
            e.printStackTrace();
            return false;
        }
    }

    // Método READ - Informa quantas missões foram concluídas por determinado usuário.
    public int contarConcluidas(String usuarioEmail) {
        if (usuarioEmail == null) {
            return 0;
        }
        String sql = "SELECT COUNT(*) FROM missao_concluida WHERE usuario_email = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, usuarioEmail);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao contar missões concluídas:");
            e.printStackTrace();
            return 0;
        }
    }

    // Método READ - Informa as recompensas das missões concluídas por determinado usuário.
    public int calcularPontos(String usuarioEmail) {
        if (usuarioEmail == null) {
            return 0;
        }
        String sql = "SELECT COALESCE(SUM(m.recompensa), 0) "
                + "FROM missao_concluida mc JOIN missao m ON m.id = mc.missao_id "
                + "WHERE mc.usuario_email = ?";
        try (Connection conexao = ConexaoBanco.conectar();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, usuarioEmail);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            System.out.println("Erro ao calcular pontos das missões:");
            e.printStackTrace();
            return 0;
        }
    }

    // Método que converte um registro do banco de dados em objeto Missao.
    private Missao mapearMissao(ResultSet rs) throws SQLException {
        return new Missao(rs.getString("id"), rs.getString("campus_id"),
                rs.getString("ponto_interesse_id"), rs.getString("titulo"),
                rs.getString("descricao"), rs.getInt("recompensa"));
    }
}