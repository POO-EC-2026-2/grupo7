package src.Controller;

import src.Model.Evento;
import src.Model.Usuario;
import src.Model.EventoDAO;

import java.util.ArrayList;

// Classe das regras de cadastro e participação em eventos.
public class EventoController {
    // Atributos.
    private final EventoDAO eventoDAO;

    // Construtor.
    public EventoController() {
        eventoDAO = new EventoDAO();
    }

    // Método CREATE - Cadastra eventos.
    public boolean cadastrarEvento(Evento evento) {
        if (evento == null) {
            return false;
        }

        return eventoDAO.salvar(evento);
    }

    // Métodos READ - Informa eventos.
    public ArrayList<Evento> listarEventos() {
        return eventoDAO.listarTodos();
    }

    public Evento buscarEventoPorId(String id) {
        if (id == null) {
            return null;
        }

        return eventoDAO.buscarPorId(id);
    }

    // Método UPDATE - Atualiza eventos.
    public boolean atualizarEvento(String id, Evento novosDados) {
        if (id == null || novosDados == null) {
            return false;
        }

        Evento evento = eventoDAO.buscarPorId(id);

        if (evento == null) {
            return false;
        }

        evento.setTitulo(novosDados.getTitulo());
        evento.setData(novosDados.getData());
        evento.setHorario(novosDados.getHorario());
        evento.setLocal(novosDados.getLocal());
        evento.setDescricao(novosDados.getDescricao());

        return eventoDAO.atualizar(evento);
    }

    // Método DELETE - Exclui eventos.
    public boolean excluirEvento(String id) {
        if (id == null) {
            return false;
        }

        return eventoDAO.excluir(id);
    }

    // Método CREATE - Inscreve usuário em um evento.
    public boolean participarEvento(String id, Usuario usuario) {
        if (id == null || usuario == null) {
            return false;
        }

        if (eventoDAO.buscarPorId(id) == null) {
            return false;
        }

        if (eventoDAO.usuarioParticipa(id, usuario)) {
            return false;
        }

        return eventoDAO.adicionarParticipante(id, usuario);
    }

    // Método DELETE - Remove inscrição de usuário de um evento.
    public boolean sairEvento(String id, Usuario usuario) {
        if (id == null || usuario == null) {
            return false;
        }

        if (!eventoDAO.usuarioParticipa(id, usuario)) {
            return false;
        }

        return eventoDAO.removerParticipante(id, usuario);
    }
}
