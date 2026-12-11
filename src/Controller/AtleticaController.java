package src.Controller;

import src.Model.Atletica;
import java.util.ArrayList;

// Classe de controle das atléticas.
public class AtleticaController {
    // Atributos.
    private ArrayList<Atletica> atleticas;

    // Construtor.
    public AtleticaController() {
        atleticas = new ArrayList<>();
    }

    // Método CREATE - Cadastrar atléticas.
    public void cadastrarAtletica(Atletica atletica) {
        atleticas.add(atletica);
    }

    // Métodos READ - Informar atléticas.
    public ArrayList<Atletica> listarAtleticas() {
        return new ArrayList<>(atleticas);
    }

    public Atletica buscarAtletica(String nome) {
        for (Atletica atletica : atleticas) {
            if (atletica.getNome().equalsIgnoreCase(nome)) {
                return atletica;
            }
        }

        return null;
    }

    // Método UPDATE - Atualizar atléticas.
    public boolean atualizarAtletica(String nome, String novoNome, String novaDescricao) {
        Atletica atletica = buscarAtletica(nome);

        if (atletica != null) {
            atletica.setNome(novoNome);
            atletica.setDescricao(novaDescricao);
            return true;
        }

        return false;
    }

    // Método DELETE - Excluir atléticas.
    public boolean excluirAtletica(String nome) {
        Atletica atletica = buscarAtletica(nome);

        if (atletica != null) {
            atleticas.remove(atletica);
            return true;
        }

        return false;
    }
}
