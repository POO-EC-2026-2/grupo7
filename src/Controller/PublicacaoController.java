package src.Controller;

import src.Model.Publicacao;
import src.Model.PublicacaoDAO;

import java.sql.SQLException;
import java.util.List;

// Classe de controle das publicações e das operações de acesso aos dados.
public class PublicacaoController {
    // Atributos.
    private final PublicacaoDAO publicacaoDAO;

    // Construtor.
    public PublicacaoController() {
        publicacaoDAO = new PublicacaoDAO();
    }

    // Método CREATE - Cadastra ou registra informações.
    public Publicacao cadastrar(String autorEmail, String autorNome, String titulo, String conteudo) {
        Publicacao publicacao = new Publicacao(autorEmail, autorNome, titulo, conteudo);

        try {
            publicacaoDAO.salvar(publicacao);
            return publicacao;
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível cadastrar a publicação.", e);
        }
    }

    // Método READ - Consulta e informa dados.
    public List<Publicacao> listarTodas() {
        try {
            return publicacaoDAO.listarTodas();
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível listar as publicações.", e);
        }
    }

    // Método READ - Consulta e informa dados.
    public Publicacao buscarPorId(String id) {
        try {
            return publicacaoDAO.buscarPorId(id);
        } catch (SQLException e) {
            throw new IllegalStateException("Não foi possível buscar a publicação.", e);
        }
    }

    // Método UPDATE - Atualiza informações.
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

    // Método DELETE - Exclui ou remove informações.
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
