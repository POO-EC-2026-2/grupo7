package src.Controller;

import src.Model.Monitoria;
import src.Model.MonitoriaDAO;

import java.util.List;

// Classe de controle das monitorias acadêmicas e das operações de acesso aos dados.
public class MonitoriaController {
    // Atributos.
    private static final MonitoriaController instancia = new MonitoriaController();
    private final MonitoriaDAO dao;

    // Construtor.
    private MonitoriaController() {
        dao = new MonitoriaDAO();
    }

    // Método utilizado para obter a instância única do controlador.
    public static MonitoriaController getInstancia() {
        return instancia;
    }

    // Método CREATE - Cadastra monitorias.
    public Monitoria cadastrar(String autorEmail, String autorNome, String disciplina, String titulo,
                               String descricao, String modalidade, String localOuLink) {
        Monitoria monitoria = new Monitoria(
            autorEmail,
            autorNome,
            disciplina,
            titulo,
            descricao,
            modalidade,
            localOuLink
        );

        if (!dao.salvar(monitoria)) {
            throw new IllegalStateException(
                "Não foi possível salvar a monitoria no banco de dados. Verifique se o usuário está cadastrado."
            );
        }

        return monitoria;
    }

    // Método READ - Consulta e informa monitorias.
    public List<Monitoria> listarTodas() {
        return dao.listarTodas();
    }

    // Método READ - Consulta e informa monitorias pelo id.
    public Monitoria buscarPorId(String id) {
        return dao.buscarPorId(id);
    }

    // Método UPDATE - Atualiza monitorias.
    public boolean editar(String id, String autorEmail, String disciplina, String titulo, String descricao,
                          String modalidade, String localOuLink) {
        Monitoria monitoria = buscarPorId(id);

        if (monitoria == null || autorEmail == null || !monitoria.getAutorEmail().equalsIgnoreCase(autorEmail)) {
            return false;
        }

        monitoria.setDisciplina(disciplina);
        monitoria.setTitulo(titulo);
        monitoria.setDescricao(descricao);
        monitoria.setModalidade(modalidade);
        monitoria.setLocalOuLink(localOuLink);

        if (!dao.atualizar(monitoria)) {
            throw new IllegalStateException("Não foi possível atualizar a monitoria no banco de dados.");
        }

        return true;
    }

    // Método DELETE - Exclui monitorias.
    public boolean excluir(String id, String autorEmail) {
        Monitoria monitoria = buscarPorId(id);

        if (monitoria == null || autorEmail == null
                || !monitoria.getAutorEmail().equalsIgnoreCase(autorEmail)) {
            return false;
        }

        if (!dao.excluir(id, autorEmail)) {
            throw new IllegalStateException("Não foi possível excluir a monitoria do banco de dados.");
        }

        return true;
    }
}