package src.Model;

// Conexão ativa com o banco de dados.
import java.sql.Connection;
// Gerenciamento dos drivers JDBC e estabelecimento de conexões.
import java.sql.DriverManager;
// Exceção relacionada a operações de banco de dados.
import java.sql.SQLException;
// Objeto utilizado para executar comandos SQL diretamente.
import java.sql.Statement;

// Classe que centraliza a abertura de conexões com o banco SQLite.
public class ConexaoBanco {
    // Constante de classe que representa a URL de conexão JDBC.
    private static final String URL = "jdbc:sqlite:campushub.db";

    // Construtor privado da classe.
    private ConexaoBanco() {
    }

    // Método de conexão com o banco de dados.
    public static Connection conectar() throws SQLException {
        // Variável de abertura da conexão com o banco de dados.
        Connection conexao = DriverManager.getConnection(URL);

        // O SQLite precisa desta configuração em cada conexão para respeitar as chaves estrangeiras.
        try (Statement comando = conexao.createStatement()) {
            comando.execute("PRAGMA foreign_keys = ON;");
            return conexao;
        } catch (SQLException e) {
            conexao.close();
            throw e;
        }
    }
}
