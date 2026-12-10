package src.Model;

// Conexão ativa com o banco de dados.
import java.sql.Connection;
// Exceção relacionada a operações de banco de dados.
import java.sql.SQLException;
// Objeto utilizado para executar comandos SQL diretamente.
import java.sql.Statement;

// Classe que cria as tabelas necessárias na primeira execução do sistema.
public class BancoDados {
    // Método responsável por preparar o banco de dados.
    public static void inicializar() {
        // Tabela principal de publicação.
        String sqlPublicacao = """
            CREATE TABLE IF NOT EXISTS publicacao (
                id TEXT PRIMARY KEY,
                autor_email TEXT NOT NULL,
                autor_nome TEXT NOT NULL,
                titulo TEXT NOT NULL,
                conteudo TEXT NOT NULL,
                data_criacao TEXT NOT NULL,
                data_atualizacao TEXT NOT NULL
            );
        """;

        // Tabela principal de usuários.
        String sqlUsuario = """
            CREATE TABLE IF NOT EXISTS usuario (
                email TEXT PRIMARY KEY COLLATE NOCASE,
                nome TEXT NOT NULL,
                senha_hash TEXT NOT NULL,
                senha_salt TEXT NOT NULL,
                universidade TEXT,
                curso TEXT,
                foto_perfil_path TEXT
            );
        """;

        // Tabela da relação entre usuários e interesses.
        String sqlUsuarioInteresse = """
            CREATE TABLE IF NOT EXISTS usuario_interesse (
                usuario_email TEXT NOT NULL,
                interesse TEXT NOT NULL,

                PRIMARY KEY (usuario_email, interesse),

                FOREIGN KEY (usuario_email)
                    REFERENCES usuario(email)
                    ON DELETE CASCADE
            );
        """;

        // Tabela principal de eventos.
        String sqlEvento = """
            CREATE TABLE IF NOT EXISTS evento (
                id TEXT PRIMARY KEY,
                titulo TEXT NOT NULL,
                data TEXT NOT NULL,
                horario TEXT NOT NULL,
                local TEXT NOT NULL,
                descricao TEXT,
                organizador_email TEXT,

                FOREIGN KEY (organizador_email)
                    REFERENCES usuario(email)
                    ON DELETE SET NULL
            );
        """;

        // Tabela da relação entre eventos e participantes.
        String sqlEventoParticipante = """
            CREATE TABLE IF NOT EXISTS evento_participante (
                evento_id TEXT NOT NULL,
                usuario_email TEXT NOT NULL,

                PRIMARY KEY (evento_id, usuario_email),

                FOREIGN KEY (evento_id)
                    REFERENCES evento(id)
                    ON DELETE CASCADE,

                FOREIGN KEY (usuario_email)
                    REFERENCES usuario(email)
                    ON DELETE CASCADE
            );
        """;

        // Tabela principal de grupos.
        String sqlGrupo = """
            CREATE TABLE IF NOT EXISTS grupo (
                id TEXT PRIMARY KEY,
                nome TEXT NOT NULL,
                descricao TEXT,
                criador_email TEXT,

                FOREIGN KEY (criador_email)
                    REFERENCES usuario(email)
                    ON DELETE SET NULL
            );
        """;

        // Tabela da relação entre grupos e participantes.
        String sqlGrupoMembro = """
            CREATE TABLE IF NOT EXISTS grupo_membro (
                grupo_id TEXT NOT NULL,
                usuario_email TEXT NOT NULL,

                PRIMARY KEY (grupo_id, usuario_email),

                FOREIGN KEY (grupo_id)
                    REFERENCES grupo(id)
                    ON DELETE CASCADE,

                FOREIGN KEY (usuario_email)
                    REFERENCES usuario(email)
                    ON DELETE CASCADE
            );
        """;

        // Tabela principal de compromissos.
        String sqlCompromisso = """
            CREATE TABLE IF NOT EXISTS compromisso_academico (
                id TEXT PRIMARY KEY,
                criador_email TEXT NOT NULL,
                criador_nome TEXT NOT NULL,
                tipo TEXT NOT NULL CHECK (tipo IN ('PESSOAL', 'EVENTO_ACADEMICO')),
                titulo TEXT NOT NULL,
                descricao TEXT,
                inicio TEXT NOT NULL,
                fim TEXT,
                local TEXT,
                categoria TEXT NOT NULL,
                status TEXT NOT NULL,
                aprovador_email TEXT,
                data_criacao TEXT NOT NULL,
                data_atualizacao TEXT NOT NULL,
                FOREIGN KEY (criador_email) REFERENCES usuario(email) ON DELETE CASCADE,
                FOREIGN KEY (aprovador_email) REFERENCES usuario(email) ON DELETE SET NULL
            );
        """;

        // Tabela principal de missões.
        String sqlMissao = """
            CREATE TABLE IF NOT EXISTS missao (
                id TEXT PRIMARY KEY,
                campus_id TEXT NOT NULL,
                ponto_interesse_id TEXT NOT NULL,
                titulo TEXT NOT NULL,
                descricao TEXT,
                recompensa INTEGER NOT NULL CHECK (recompensa >= 0)
            );
        """;

        // Tabela da relação entre missões concluídas e usuários.
        String sqlMissaoConcluida = """
            CREATE TABLE IF NOT EXISTS missao_concluida (
                missao_id TEXT NOT NULL,
                usuario_email TEXT NOT NULL COLLATE NOCASE,
                data_conclusao TEXT NOT NULL,
                PRIMARY KEY (missao_id, usuario_email),
                FOREIGN KEY (missao_id) REFERENCES missao(id) ON DELETE CASCADE,
                FOREIGN KEY (usuario_email) REFERENCES usuario(email) ON DELETE CASCADE
            );
        """;

        // Tabela principal de monitorias acadêmicas.
        String sqlMonitoria = """
            CREATE TABLE IF NOT EXISTS monitoria (
                id TEXT PRIMARY KEY,
                autor_email TEXT NOT NULL COLLATE NOCASE,
                autor_nome TEXT NOT NULL,
                disciplina TEXT NOT NULL,
                titulo TEXT NOT NULL,
                descricao TEXT,
                modalidade TEXT NOT NULL,
                local_ou_link TEXT,
                data_criacao TEXT NOT NULL,
                data_atualizacao TEXT NOT NULL,
                FOREIGN KEY (autor_email) REFERENCES usuario(email) ON DELETE CASCADE
            );
        """;

        // Tabela principal de materiais de estudo.
        String sqlMaterialEstudo = """
            CREATE TABLE IF NOT EXISTS material_estudo (
                id TEXT PRIMARY KEY,
                autor_email TEXT NOT NULL COLLATE NOCASE,
                autor_nome TEXT NOT NULL,
                titulo TEXT NOT NULL,
                descricao TEXT,
                disciplina TEXT NOT NULL,
                tipo TEXT NOT NULL,
                link TEXT,
                data_criacao TEXT NOT NULL,
                data_atualizacao TEXT NOT NULL,
                FOREIGN KEY (autor_email) REFERENCES usuario(email) ON DELETE CASCADE
            );
        """;

        // Criação das tabelas.
        try (Connection conexao = ConexaoBanco.conectar(); Statement stmt = conexao.createStatement()) {
            stmt.execute(sqlPublicacao);
            stmt.execute(sqlUsuario);
            stmt.execute(sqlUsuarioInteresse);
            stmt.execute(sqlEvento);
            stmt.execute(sqlEventoParticipante);
            stmt.execute(sqlGrupo);
            stmt.execute(sqlGrupoMembro);
            stmt.execute(sqlCompromisso);
            stmt.execute(sqlMissao);
            stmt.execute(sqlMissaoConcluida);
            stmt.execute(sqlMonitoria);
            stmt.execute(sqlMaterialEstudo);

            System.out.println("Banco de dados inicializado.");
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível inicializar o banco de dados.", e);
        }
    }
}
