package Controller;


import Model.Publicacao;
import Model.PublicacaoDAO;

import java.sql.SQLException;
import java.util.List;

/** Aplica as regras de criação, edição e exclusão de publicações. */
public class PublicacaoController {
    private final PublicacaoDAO publicacaoDAO;

    public PublicacaoController() {
        publicacaoDAO = new PublicacaoDAO();
    }

    // Cadastrar publicação
    public Publicacao cadastrar(String autorEmail, String autorNome, String titulo, String conteudo) {
        Publicacao publicacao = new Publicacao(autorEmail, autorNome, titulo, conteudo);

        try {
            publicacaoDAO.salvar(publicacao);
            return publicacao;
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível cadastrar a publicação.", e);
        }
    }

    // Listar publicações da mais recente para a mais antiga
    public List<Publicacao> listarTodas() {
        try {
            return publicacaoDAO.listarTodas();
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível listar as publicações.", e);
        }
    }

    // Buscar publicação pelo ID
    public Publicacao buscarPorId(String id) {
        try {
            return publicacaoDAO.buscarPorId(id);
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível buscar a publicação.", e);
        }
    }

    // Editar publicação
    public boolean editar(String id, String autorEmail, String novoTitulo, String novoConteudo) {
        Publicacao publicacao = buscarPorId(id);

        if (publicacao == null || !publicacao.getAutorEmail().equals(autorEmail)) {
            return false;
        }

        publicacao.setTitulo(novoTitulo);
        publicacao.setConteudo(novoConteudo);

        try {
            return publicacaoDAO.atualizar(publicacao);
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível editar a publicação.", e);
        }
    }

    // Excluir publicação
    public boolean excluir(String id, String autorEmail) {
        Publicacao publicacao = buscarPorId(id);

        if (publicacao == null || !publicacao.getAutorEmail().equals(autorEmail)) {
            return false;
        }

        try {
            return publicacaoDAO.excluir(id);
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível excluir a publicação.", e);
        }
    }
}
