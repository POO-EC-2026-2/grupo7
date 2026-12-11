package src.Model;

// Conexão ativa com o banco de dados.
import java.sql.Connection;
// Execução de comandos SQL parametrizados.
import java.sql.PreparedStatement;
// Representação do conjunto de resultados de uma consulta SQL.
import java.sql.ResultSet;
// Exceção relacionada a operações de banco de dados.
import java.sql.SQLException;
// Representação da data e do horário.
import java.time.LocalDateTime;
// Implementação de uma lista dinâmica.
import java.util.ArrayList;
// Coleção ordenada de elementos.
import java.util.List;

// Classe que executa as operações SQL do mural de publicações.
public class PublicacaoDAO {
    // Método CREATE - Cadastra publicações.
    public void salvar(Publicacao publicacao) throws SQLException {
        String sql = """
            INSERT INTO publicacao (
                id, autor_email, autor_nome, titulo,
                conteudo, data_criacao, data_atualizacao
            ) VALUES (?, ?, ?, ?, ?, ?, ?);
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, publicacao.getId());
            stmt.setString(2, publicacao.getAutorEmail());
            stmt.setString(3, publicacao.getAutorNome());
            stmt.setString(4, publicacao.getTitulo());
            stmt.setString(5, publicacao.getConteudo());
            stmt.setString(6, publicacao.getDataCriacao().toString());
            stmt.setString(7, publicacao.getDataAtualizacao().toString());

            stmt.executeUpdate();
        }
    }

    // Método READ - Informa todas as publicações.
    public List<Publicacao> listarTodas() throws SQLException {
        List<Publicacao> publicacoes = new ArrayList<>();

        String sql = """
            SELECT id, autor_email, autor_nome, titulo,
                   conteudo, data_criacao, data_atualizacao
            FROM publicacao
            ORDER BY data_criacao DESC;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                publicacoes.add(mapearPublicacao(rs));
            }
        }

        return publicacoes;
    }

    // Método READ - Informa publicações por id.
    public Publicacao buscarPorId(String id) throws SQLException {
        String sql = """
            SELECT id, autor_email, autor_nome, titulo,
                   conteudo, data_criacao, data_atualizacao
            FROM publicacao
            WHERE id = ?;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearPublicacao(rs);
                }
            }
        }

        return null;
    }

    // Método UPDATE - Atualiza publicações.
    public boolean atualizar(Publicacao publicacao) throws SQLException {
        String sql = """
            UPDATE publicacao
            SET titulo = ?,
                conteudo = ?,
                data_atualizacao = ?
            WHERE id = ?;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, publicacao.getTitulo());
            stmt.setString(2, publicacao.getConteudo());
            stmt.setString(3, publicacao.getDataAtualizacao().toString());
            stmt.setString(4, publicacao.getId());

            return stmt.executeUpdate() > 0;
        }
    }

    // Método DELETE - Exclui publicações.
    public boolean excluir(String id) throws SQLException {
        String sql = "DELETE FROM publicacao WHERE id = ?;";

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, id);

            return stmt.executeUpdate() > 0;
        }
    }

    // Método que converte um registro do banco em objeto Publicacao.
    private Publicacao mapearPublicacao(ResultSet rs) throws SQLException {
        return new Publicacao(
            rs.getString("id"),
            rs.getString("autor_email"),
            rs.getString("autor_nome"),
            rs.getString("titulo"),
            rs.getString("conteudo"),
            LocalDateTime.parse(rs.getString("data_criacao")),
            LocalDateTime.parse(rs.getString("data_atualizacao"))
        );
    }
}
