package src.Controller;

import src.Model.Usuario;
import src.Model.UsuarioDAO;

import java.sql.SQLException;
import java.util.ArrayList;

// Classe das ações de usuário e solicitações ao DAO do acesso aos dados.
public class UsuarioController {
    // Atributos.
    private final UsuarioDAO usuarioDAO;

    // Construtor.
    public UsuarioController() {
        usuarioDAO = new UsuarioDAO();
    }

    // Métodos CREATE - Cadastra usuários.
    public void cadastrarUsuario(Usuario usuario) {
        try {
            usuarioDAO.salvar(usuario);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao cadastrar usuário no banco de dados.", e);
        }
    }

    public boolean cadastrarUsuarioSeguro(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            return false;
        }

        if (usuario.getSenha() == null || usuario.getSenha().isEmpty()) {
            return false;
        }

        try {
            usuarioDAO.salvar(usuario);
            return true;
        } catch (SQLException e) {
            if (e.getErrorCode() == 19) {
                return false;
            }

            throw new IllegalStateException("Erro ao cadastrar usuário.", e);
        }
    }

    // Métodos READ - Informa usuários.
    public ArrayList<Usuario> listarUsuarios() {
        try {
            return usuarioDAO.listarTodos();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar usuários.", e);
        }
    }

    public Usuario buscarUsuario(String nome) {
        if (nome == null) {
            return null;
        }

        for (Usuario usuario : listarUsuarios()) {
            if (usuario.getNome() != null && usuario.getNome().equalsIgnoreCase(nome.trim())) {
                return usuario;
            }
        }

        return null;
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        try {
            return usuarioDAO.buscarPorEmail(email);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao buscar usuário por e-mail.", e);
        }
    }

    // Métodos READ - Informa universidades.
    public ArrayList<String> listarUniversidades() {
        try {
            return usuarioDAO.listarUniversidades();
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao listar universidades.", e);
        }
    }

    // Método utilizado para autenticar usuários.
    public Usuario autenticarUsuario(String email, String senha) {
        try {
            return usuarioDAO.autenticar(email, senha);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao autenticar usuário.", e);
        }
    }

    // Métodos UPDATE - Atualiza usuários.
    public boolean atualizarUsuario(String nome, String novoNome, String novaUniversidade, String novoCurso) {
        Usuario usuario = buscarUsuario(nome);

        if (usuario == null) {
            return false;
        }

        try {
            return usuarioDAO.atualizar(usuario.getEmail(), novoNome, novaUniversidade, novoCurso);
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao atualizar usuário.", e);
        }
    }

    public boolean atualizarPerfil(String emailAtual, Usuario usuario) {
        try {
            return usuarioDAO.atualizarPerfil(emailAtual, usuario);
        } catch (SQLException e) {
            // E-mail já pertencente a outro usuário.
            if (e.getErrorCode() == 19) {
                return false;
            }

            throw new IllegalStateException("Erro ao atualizar perfil.", e);
        }
    }

    // Método DELETE - Exclui usuários.
    public boolean excluirUsuario(String nome) {
        Usuario usuario = buscarUsuario(nome);

        if (usuario == null) {
            return false;
        }

        try {
            return usuarioDAO.excluir(usuario.getEmail());
        } catch (SQLException e) {
            throw new IllegalStateException("Erro ao excluir usuário.", e);
        }
    }
}
