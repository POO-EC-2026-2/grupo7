package src.Controller;

import src.Model.AtividadeAcademica;
import java.util.ArrayList;

// Classe de controle das atividades.
public class AtividadeAcademicaController {
    // Atributos.
    private ArrayList<AtividadeAcademica> atividades;

    // Construtor.
    public AtividadeAcademicaController() {
        atividades = new ArrayList<>();
    }

    // Método CREATE - Cadastrar atividades.
    public void cadastrarAtividade(AtividadeAcademica atividade) {
        atividades.add(atividade);
    }

    // Métodos READ - Informar atividades.
    public ArrayList<AtividadeAcademica> listarAtividades() {
        return new ArrayList<>(atividades);
    }

    public AtividadeAcademica buscarAtividade(String tipo) {
        for (AtividadeAcademica atividade : atividades) {
            if (atividade.getTipo().equalsIgnoreCase(tipo)) {
                return atividade;
            }
        }

        return null;
    }

    // Método UPDATE - Atualizar atividades.
    public boolean atualizarAtividade(String tipo, String novoTipo, String novaDescricao) {
        AtividadeAcademica atividade = buscarAtividade(tipo);

        if (atividade != null) {
            atividade.setTipo(novoTipo);
            atividade.setDescricao(novaDescricao);
            return true;
        }

        return false;
    }

    // Método DELETE - Excluir atividades.
    public boolean excluirAtividade(String tipo) {
        AtividadeAcademica atividade = buscarAtividade(tipo);

        if (atividade != null) {
            atividades.remove(atividade);
            return true;
        }

        return false;
    }
}
