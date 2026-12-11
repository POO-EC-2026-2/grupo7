package src.Controller;

import src.Model.Grupo;
import src.Model.GrupoDAO;
import src.Model.Usuario;

import java.util.ArrayList;

// Classe das regras de cadastro e participação em grupos.
public class GrupoController {
    // Atributos.
    private final GrupoDAO grupoDAO;

    // Construtor.
    public GrupoController() {
        grupoDAO = new GrupoDAO();
        cadastrarGruposIniciais();
    }

    // Métodos CREATE - Cadastra grupos.
    private void cadastrarGruposIniciais() {
        ArrayList<Grupo> existentes = grupoDAO.listarTodos();

        cadastrarSeNaoExistir(
            existentes,
            "Tecnologia e Programação",
            "Um espaço para compartilhar projetos, aprender programação e trocar experiências."
        );

        cadastrarSeNaoExistir(
            existentes,
            "Arte e Cultura",
            "Para quem gosta de música, literatura, cinema, desenho e outras expressões artísticas."
        );

        cadastrarSeNaoExistir(
            existentes,
            "Ciência e Pesquisa",
            "Conecte-se com estudantes interessados em pesquisa, ciência e iniciação acadêmica."
        );

        cadastrarSeNaoExistir(
            existentes,
            "Jogos e Cultura Geek",
            "Um ponto de encontro para fãs de jogos, RPG, tecnologia e cultura geek."
        );
    }

    private void cadastrarSeNaoExistir(ArrayList<Grupo> existentes, String nome, String descricao) {
        for (Grupo grupo : existentes) {
            if (grupo.getNome() != null && grupo.getNome().equalsIgnoreCase(nome)) {
                return;
            }
        }

        Grupo novoGrupo = new Grupo(nome, descricao, null);
        grupoDAO.salvar(novoGrupo);
    }

    public boolean cadastrarGrupo(Grupo grupo) {
        if (grupo == null || grupo.getNome() == null || grupo.getNome().trim().isEmpty()) {
            return false;
        }

        return grupoDAO.salvar(grupo);
    }

    // Método READ - Informa grupos.
    public ArrayList<Grupo> listarGrupos() {
        return grupoDAO.listarTodos();
    }

    public Grupo buscarGrupoPorId(String id) {
        if (id == null) {
            return null;
        }

        return grupoDAO.buscarPorId(id);
    }

    // Método UPDATE - Atualiza grupos.
    public boolean atualizarGrupo(Grupo grupo) {
        if (grupo == null) {
            return false;
        }

        return grupoDAO.atualizar(grupo);
    }

    // Método DETERE - Exclui grupos.
    public boolean excluirGrupo(String id) {
        if (id == null) {
            return false;
        }

        return grupoDAO.excluir(id);
    }

    // Método CREATE - Adiciona usuário a um grupo.
    public boolean participarGrupo(String grupoId, Usuario usuario) {
        if (grupoId == null || usuario == null) {
            return false;
        }

        return grupoDAO.participar(grupoId, usuario);
    }

    // Método DELETE - Remove usuário de um grupo.
    public boolean sairGrupo(String grupoId, Usuario usuario) {
        if (grupoId == null || usuario == null) {
            return false;
        }

        return grupoDAO.sair(grupoId, usuario);
    }

    // Método READ - Verificar se usuário participa de um grupo.
    public boolean usuarioParticipa(String grupoId, Usuario usuario) {
        if (grupoId == null || usuario == null) {
            return false;
        }

        return grupoDAO.usuarioParticipa(grupoId, usuario);
    }
}
