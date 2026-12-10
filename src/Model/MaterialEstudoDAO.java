package src.Model;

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
// Representação de data e horário, sem armazenar informações de fuso horário.
import java.time.LocalDateTime;

// Classe que executa as operações SQL relacionadas aos materiais de estudo.
public class MaterialEstudoDAO {
    // Método CREATE - Cadastra materiais de estudo.
    public boolean salvar(MaterialEstudo material) {
        if (material == null) {
            return false;
        }
        String sql = "INSERT INTO material_estudo (id, autor_email, autor_nome, titulo, descricao, disciplina, tipo, link, data_criacao, data_atualizacao) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, material.getId());
            stmt.setString(2, material.getAutorEmail());
            stmt.setString(3, material.getAutorNome());
            stmt.setString(4, material.getTitulo());
            stmt.setString(5, material.getDescricao());
            stmt.setString(6, material.getDisciplina());
            stmt.setString(7, material.getTipo().name());
            stmt.setString(8, material.getLink());
            stmt.setString(9, material.getDataCriacao().toString());
            stmt.setString(10, material.getDataAtualizacao().toString());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao salvar material de estudo: " + e.getMessage());
            return false;
        }
    }

    // Método READ - Informa todos os materiais de estudo.
    public List<MaterialEstudo> listarTodos() {
        List<MaterialEstudo> resultado = new ArrayList<>();
        String sql = "SELECT * FROM material_estudo ORDER BY data_criacao DESC";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar materiais: " + e.getMessage());
        }
        return resultado;
    }

    // Método READ - Informa um material de estudo pelo seu id.
    public MaterialEstudo buscarPorId(String id) {
        if (id == null) {
            return null;
        }
        String sql = "SELECT * FROM material_estudo WHERE id=?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) { return rs.next() ? mapear(rs) : null; }
        } catch (SQLException e) {
            System.err.println("Erro ao buscar material: " + e.getMessage());
            return null;
        }
    }

    // Método READ - Informa materiais de estudo por pesquisa.
    public List<MaterialEstudo> pesquisar(String busca, String disciplina, MaterialEstudo.Tipo tipo) {
        StringBuilder sql = new StringBuilder("SELECT * FROM material_estudo WHERE 1=1");
        List<String> parametros = new ArrayList<>();
        if (busca != null && !busca.isBlank()) {
            sql.append(" AND (LOWER(titulo) LIKE ? OR LOWER(disciplina) LIKE ?)");
            String termo = "%" + busca.trim().toLowerCase() + "%";
            parametros.add(termo);
            parametros.add(termo);
        }
        if (disciplina != null && !disciplina.isBlank()) {
            sql.append(" AND LOWER(disciplina)=?");
            parametros.add(disciplina.trim().toLowerCase());
        }
        if (tipo != null) {
            sql.append(" AND tipo=?");
            parametros.add(tipo.name());
        }
        sql.append(" ORDER BY data_criacao DESC");
        List<MaterialEstudo> resultado = new ArrayList<>();
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametros.size(); i++) stmt.setString(i + 1, parametros.get(i));
            try (ResultSet rs = stmt.executeQuery()) { while (rs.next()) resultado.add(mapear(rs)); }
        } catch (SQLException e) {
            System.err.println("Erro ao pesquisar materiais: " + e.getMessage());
        }
        return resultado;
    }

    // Método UPDATE - Atualiza materiais de estudo.
    public boolean atualizar(MaterialEstudo material) {
        if (material == null) {
            return false;
        }
        String sql = "UPDATE material_estudo SET titulo=?, descricao=?, disciplina=?, tipo=?, link=?, data_atualizacao=? WHERE id=? AND autor_email=?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, material.getTitulo());
            stmt.setString(2, material.getDescricao());
            stmt.setString(3, material.getDisciplina());
            stmt.setString(4, material.getTipo().name());
            stmt.setString(5, material.getLink());
            stmt.setString(6, material.getDataAtualizacao().toString());
            stmt.setString(7, material.getId());
            stmt.setString(8, material.getAutorEmail());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar material: " + e.getMessage());
            return false;
        }
    }

    // Método DELETE - Exclui materiais de estudo.
    public boolean excluir(String id, String autorEmail) {
        if (id == null || autorEmail == null) {
            return false;
        }
        String sql = "DELETE FROM material_estudo WHERE id=? AND autor_email=?";
        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);
            stmt.setString(2, autorEmail);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro ao excluir material: " + e.getMessage());
            return false;
        }
    }

    // Método que converte um registro do banco de dados em objeto MaterialEstudo.
    private MaterialEstudo mapear(ResultSet rs) throws SQLException {
        return new MaterialEstudo(rs.getString("id"), rs.getString("autor_email"), rs.getString("autor_nome"),
                rs.getString("titulo"), rs.getString("descricao"), rs.getString("disciplina"),
                MaterialEstudo.Tipo.valueOf(rs.getString("tipo")), rs.getString("link"),
                LocalDateTime.parse(rs.getString("data_criacao")), LocalDateTime.parse(rs.getString("data_atualizacao")));
    }
}