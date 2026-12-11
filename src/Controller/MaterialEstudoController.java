package src.Controller;

import src.Model.MaterialEstudo;
import src.Model.MaterialEstudo.Tipo;
import src.Model.MaterialEstudoDAO;

import java.util.List;

// Classe de controle dos materiais de estudo e das operações de acesso aos dados.
public class MaterialEstudoController {
    // Atributos.
    private static final MaterialEstudoController instancia = new MaterialEstudoController();
    private final MaterialEstudoDAO dao;

    // Construtor.
    private MaterialEstudoController() {
        dao = new MaterialEstudoDAO();
    }

    // Método utilizado para obter a instância única do controlador.
    public static MaterialEstudoController getInstancia() {
        return instancia;
    }

    // Método CREATE - Cadastra materiais de estudo.
    public MaterialEstudo cadastrar(String autorEmail, String autorNome, String titulo, String descricao,
                                    String disciplina, Tipo tipo, String link) {
        validarDados(autorEmail, autorNome, titulo, disciplina, tipo);

        MaterialEstudo material = new MaterialEstudo(
            autorEmail.trim(),
            autorNome.trim(),
            titulo.trim(),
            limpar(descricao),
            disciplina.trim(),
            tipo,
            limpar(link)
        );

        if (!dao.salvar(material)) {
            throw new IllegalStateException(
                "Não foi possível salvar o material no banco de dados. Verifique se o usuário está cadastrado."
            );
        }

        return material;
    }

    // Método READ - Consulta e informa materiais de estudo.
    public List<MaterialEstudo> listarTodos() {
        return dao.listarTodos();
    }

    // Método READ - Consulta e informa materiais de estudo pelo id.
    public MaterialEstudo buscarPorId(String id) {
        return dao.buscarPorId(id);
    }

    // Método READ - Pesquisa materiais de estudo.
    public List<MaterialEstudo> pesquisar(String busca, String disciplina, Tipo tipo) {
        return dao.pesquisar(busca, disciplina, tipo);
    }

    // Método UPDATE - Atualiza materiais de estudo.
    public boolean editar(String id, String emailUsuario, String titulo, String descricao,
                          String disciplina, Tipo tipo, String link) {
        MaterialEstudo material = buscarPorId(id);

        if (material == null) {
            return false;
        }

        if (emailUsuario == null || !material.getAutorEmail().equalsIgnoreCase(emailUsuario)) {
            throw new IllegalStateException("Somente o autor pode editar este material.");
        }

        validarDados(emailUsuario, material.getAutorNome(), titulo, disciplina, tipo);

        material.atualizarDados(
            titulo.trim(),
            limpar(descricao),
            disciplina.trim(),
            tipo,
            limpar(link)
        );

        if (!dao.atualizar(material)) {
            throw new IllegalStateException("Não foi possível atualizar o material no banco de dados.");
        }

        return true;
    }

    // Método DELETE - Exclui materiais de estudo.
    public boolean excluir(String id, String emailUsuario) {
        MaterialEstudo material = buscarPorId(id);

        if (material == null) {
            return false;
        }

        if (emailUsuario == null || !material.getAutorEmail().equalsIgnoreCase(emailUsuario)) {
            throw new IllegalStateException("Somente o autor pode excluir este material.");
        }

        if (!dao.excluir(id, emailUsuario)) {
            throw new IllegalStateException("Não foi possível excluir o material do banco de dados.");
        }

        return true;
    }

    // Método auxiliar - Valida os campos obrigatórios utilizados no cadastro e na edição.
    private void validarDados(String email, String nome, String titulo, String disciplina, Tipo tipo) {
        if (email == null || email.isBlank() || nome == null || nome.isBlank()
                || titulo == null || titulo.isBlank() || disciplina == null
                || disciplina.isBlank() || tipo == null) {
            throw new IllegalArgumentException("Preencha os campos obrigatórios.");
        }
    }

    // Método auxiliar - Remove espaços no início e no fim e substitui valores nulos por texto vazio.
    private String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}