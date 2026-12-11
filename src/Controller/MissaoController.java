package src.Controller;

import src.Model.Missao;
import src.Model.MissaoDAO;
import src.Model.Usuario;

import java.util.ArrayList;

// Classe de controle das missões, das conclusões e do progresso dos usuários.
public class MissaoController {
    // Atributos.
    private static MissaoController instancia;
    private final MissaoDAO missaoDAO;

    // Construtor.
    private MissaoController() {
        missaoDAO = new MissaoDAO();
        cadastrarMissoesIniciais();
    }

    // Método utilizado para obter a instância única do controlador.
    public static synchronized MissaoController getInstancia() {
        if (instancia == null) {
            instancia = new MissaoController();
        }

        return instancia;
    }

    // Método CREATE - Cadastra missões iniciais.
    private void cadastrarMissoesIniciais() {
        Missao[] iniciais = {
            new Missao("missao-001", "ufg-samambaia", "biblioteca-central",
                "Conhecimento em movimento", "Visite a Biblioteca Central e descubra um novo espaço de aprendizado.", 50),
            new Missao("missao-002", "ufg-samambaia", "restaurante-universitario",
                "Pausa para recarregar", "Conheça o Restaurante Universitário e explore um dos espaços de convivência do campus.", 30),
            new Missao("missao-003", "ufg-samambaia", "reitoria",
                "Onde tudo se conecta", "Visite a Reitoria e conheça um pouco mais sobre a administração da universidade.", 40),
            new Missao("missao-004", "ufg-samambaia", "centro-convivencia",
                "Encontro no campus", "Explore o Centro de Convivência e descubra um espaço de interação universitária.", 30)
        };

        for (Missao missao : iniciais) {
            if (missaoDAO.buscarPorId(missao.getId()) == null && !missaoDAO.salvar(missao)) {
                throw new IllegalStateException(
                    "Não foi possível cadastrar a missão inicial: " + missao.getTitulo()
                );
            }
        }
    }

    // Método CREATE - Cadastra missões.
    public boolean cadastrarMissao(Missao missao) {
        if (missao == null || missao.getId() == null || missaoDAO.buscarPorId(missao.getId()) != null) {
            return false;
        }

        if (!missaoDAO.salvar(missao)) {
            throw new IllegalStateException("Não foi possível salvar a missão no banco de dados.");
        }

        return true;
    }

    // Método READ - Consulta e informa missões.
    public ArrayList<Missao> listarMissoes() {
        return missaoDAO.listarTodas();
    }

    // Método READ - Consulta e informa missões vinculadas ao campus.
    public ArrayList<Missao> listarMissoesDoCampus(String campusId) {
        return missaoDAO.listarPorCampus(campusId);
    }

    // Método READ - Consulta e informa missões pelo id.
    public Missao buscarMissaoPorId(String id) {
        return missaoDAO.buscarPorId(id);
    }

    // Método UPDATE - Registra a conclusão de missões.
    public boolean concluirMissao(Usuario usuario, String missaoId) {
        if (usuario == null || usuario.getEmail() == null || usuario.getEmail().isBlank()
                || missaoId == null || missaoDAO.buscarPorId(missaoId) == null) {
            return false;
        }

        return missaoDAO.concluir(missaoId, usuario.getEmail().trim());
    }

    // Método READ - Verifica se o usuário já concluiu missão.
    public boolean missaoFoiConcluida(Usuario usuario, String missaoId) {
        if (usuario == null || usuario.getEmail() == null || missaoId == null) {
            return false;
        }

        return missaoDAO.foiConcluida(missaoId, usuario.getEmail().trim());
    }

    // Método READ - Consulta e informa a quantidade de pontos acumulados pelo usuário.
    public int calcularPontos(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null) {
            return 0;
        }

        return missaoDAO.calcularPontos(usuario.getEmail().trim());
    }

    // Método READ - Consulta e informa quantas missões foram concluídas pelo usuário.
    public int contarMissoesConcluidas(Usuario usuario) {
        if (usuario == null || usuario.getEmail() == null) {
            return 0;
        }

        return missaoDAO.contarConcluidas(usuario.getEmail().trim());
    }
}