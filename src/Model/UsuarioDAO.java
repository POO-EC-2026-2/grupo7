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

// Classe que executa as operações SQL relacionadas aos usuários.
public class UsuarioDAO {
    // Método CREATE - Cadastra novos usuários no banco e registra seus interesses.
    public void salvar(Usuario usuario) throws SQLException {
        if (usuario == null) {
            throw new IllegalArgumentException("Dados obrigatórios do usuário ausentes.");
        }

        String email = normalizarEmail(usuario.getEmail());

        if (email == null || usuario.getSenha() == null || usuario.getSenha().isEmpty()) {
            throw new IllegalArgumentException("Dados obrigatórios do usuário ausentes.");
        }

        String salt = SegurancaSenha.gerarSalt();
        String hash = SegurancaSenha.gerarHash(usuario.getSenha(), salt);

        String sql = """
            INSERT INTO usuario
            (email, nome, senha_hash, senha_salt, universidade, curso, foto_perfil_path)
            VALUES (?, ?, ?, ?, ?, ?, ?);
        """;

        try (Connection conexao = ConexaoBanco.conectar()) {
            conexao.setAutoCommit(false);

            try {
                try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
                    stmt.setString(1, email);
                    stmt.setString(2, usuario.getNome());
                    stmt.setString(3, hash);
                    stmt.setString(4, salt);
                    stmt.setString(5, usuario.getUniversidade());
                    stmt.setString(6, usuario.getCurso());
                    stmt.setString(7, usuario.getFotoPerfilPath());
                    stmt.executeUpdate();
                }

                salvarInteresses(conexao, email, usuario.getInteresses());
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    // Método CREATE privado - Cadastra interesses.
    private void salvarInteresses(Connection conexao, String email, List<String> interesses) throws SQLException {
        String sql = """
            INSERT INTO usuario_interesse (usuario_email, interesse)
            VALUES (?, ?);
        """;

        if (interesses == null || interesses.isEmpty()) {
            return;
        }

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            for (String interesse : interesses) {
                if (interesse != null && !interesse.trim().isEmpty()) {
                    stmt.setString(1, email);
                    stmt.setString(2, interesse.trim());
                    stmt.executeUpdate();
                }
            }
        }
    }

    // Método de verificação das credenciais de um usuário.
    public Usuario autenticar(String email, String senha) throws SQLException {
        if (email == null || senha == null) {
            return null;
        }

        String sql = """
            SELECT email, nome, senha_hash, senha_salt,
                   universidade, curso, foto_perfil_path
            FROM usuario
            WHERE email = ? COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, normalizarEmail(email));

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                boolean senhaCorreta = SegurancaSenha.verificarSenha(senha, rs.getString("senha_hash"), rs.getString("senha_salt"));

                if (!senhaCorreta) {
                    return null;
                }

                return mapearUsuario(conexao, rs);
            }
        }
    }

    // Método READ - Informa usuários por email.
    public Usuario buscarPorEmail(String email) throws SQLException {
        if (email == null) {
            return null;
        }

        String sql = """
            SELECT email, nome, universidade, curso, foto_perfil_path
            FROM usuario
            WHERE email = ? COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, normalizarEmail(email));

            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }

                return mapearUsuario(conexao, rs);
            }
        }
    }

    // Método READ - Informa todos os usuários.
    public ArrayList<Usuario> listarTodos() throws SQLException {
        ArrayList<Usuario> usuarios = new ArrayList<>();

        String sql = """
            SELECT email, nome, universidade, curso, foto_perfil_path
            FROM usuario
            ORDER BY nome COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                usuarios.add(mapearUsuario(conexao, rs));
            }
        }

        return usuarios;
    }

    // Método READ - Informa todas as universidades.
    public ArrayList<String> listarUniversidades() throws SQLException {
        ArrayList<String> universidades = new ArrayList<>();

        String sql = """
            SELECT DISTINCT universidade
            FROM usuario
            WHERE universidade IS NOT NULL AND TRIM(universidade) <> ''
            ORDER BY universidade COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                universidades.add(rs.getString("universidade"));
            }
        }

        return universidades;
    }

    // Método UPDATE - Atualiza usuários.
    public boolean atualizar(String email, String novoNome, String novaUniversidade, String novoCurso) throws SQLException {
        String sql = """
            UPDATE usuario
            SET nome = ?, universidade = ?, curso = ?
            WHERE email = ? COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, novoNome);
            stmt.setString(2, novaUniversidade);
            stmt.setString(3, novoCurso);
            stmt.setString(4, normalizarEmail(email));

            return stmt.executeUpdate() > 0;
        }
    }

    // Método DELETE - Exclui usuários.
    public boolean excluir(String email) throws SQLException {
        String sql = "DELETE FROM usuario WHERE email = ? COLLATE NOCASE;";

        try (Connection conexao = ConexaoBanco.conectar(); PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, normalizarEmail(email));

            return stmt.executeUpdate() > 0;
        }
    }

    // Método UPDATE - Atualiza perfis.
    public boolean atualizarPerfil(String emailAtual, Usuario usuario) throws SQLException {
        if (emailAtual == null || usuario == null || usuario.getEmail() == null) {
            return false;
        }

        String sqlExcluirInteresses = "DELETE FROM usuario_interesse WHERE usuario_email = ?;";

        String sqlAtualizarUsuario = """
            UPDATE usuario
            SET email = ?,
                nome = ?,
                universidade = ?,
                curso = ?,
                foto_perfil_path = ?
            WHERE email = ? COLLATE NOCASE;
        """;

        try (Connection conexao = ConexaoBanco.conectar()) {
            conexao.setAutoCommit(false);

            try {
                try (PreparedStatement stmt = conexao.prepareStatement(sqlExcluirInteresses)) {
                    stmt.setString(1, emailAtual.trim());
                    stmt.executeUpdate();
                }

                try (PreparedStatement stmt = conexao.prepareStatement(sqlAtualizarUsuario)) {
                    stmt.setString(1, usuario.getEmail().trim());
                    stmt.setString(2, usuario.getNome());
                    stmt.setString(3, usuario.getUniversidade());
                    stmt.setString(4, usuario.getCurso());
                    stmt.setString(5, usuario.getFotoPerfilPath());
                    stmt.setString(6, emailAtual.trim());

                    int linhas = stmt.executeUpdate();

                    if (linhas == 0) {
                        conexao.rollback();
                        return false;
                    }
                }

                salvarInteresses(conexao, usuario.getEmail().trim(), usuario.getInteresses());

                conexao.commit();
                return true;
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            } finally {
                conexao.setAutoCommit(true);
            }
        }
    }

    // Método privado que transforma os dados recuperados do banco em um objeto Java.
    private Usuario mapearUsuario(Connection conexao, ResultSet rs) throws SQLException {
        String email = rs.getString("email");

        ArrayList<String> interesses = new ArrayList<>();

        String sqlInteresses = """
            SELECT interesse
            FROM usuario_interesse
            WHERE usuario_email = ?
            ORDER BY interesse COLLATE NOCASE;
        """;

        try (PreparedStatement stmt = conexao.prepareStatement(sqlInteresses)) {
            stmt.setString(1, email);

            try (ResultSet rsInteresses = stmt.executeQuery()) {
                while (rsInteresses.next()) {
                    interesses.add(rsInteresses.getString("interesse"));
                }
            }
        }

        Usuario usuario = new Usuario(rs.getString("nome"), email, null, rs.getString("universidade"), rs.getString("curso"), interesses);

        usuario.setFotoPerfilPath(rs.getString("foto_perfil_path"));

        return usuario;
    }

    // Método que padroniza o e-mail removendo espaços externos.
    private String normalizarEmail(String email) {
        return email == null ? null : email.trim();
    }
}
