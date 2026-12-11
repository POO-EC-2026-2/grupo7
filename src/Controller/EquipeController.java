package src.Controller;

import src.Model.Equipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Classe de controle das equipes esportivas da Atlética.
public class EquipeController {
    // Atributos.
    private static final EquipeController instancia = new EquipeController();

    private final ArrayList<Equipe> equipes;

    // Construtor.
    private EquipeController() {
        equipes = new ArrayList<>();
        carregarDadosDemonstrativos();
    }

    // Método READ - Consulta e informa dados.
    public static EquipeController getInstancia() {
        return instancia;
    }

    // Método auxiliar.
    private void carregarDadosDemonstrativos() {
        equipes.add(new Equipe(
                "Equipe de Futsal",
                "Futsal",
                "Equipe universitária de futsal da Atlética.",
                true,
                "Consulte a Atlética para informações sobre a próxima seletiva."
        ));

        equipes.add(new Equipe(
                "Equipe de Voleibol",
                "Voleibol",
                "Equipe universitária de voleibol.",
                true,
                "Consulte a Atlética para informações sobre a próxima seletiva."
        ));

        equipes.add(new Equipe(
                "Equipe de Basquetebol",
                "Basquetebol",
                "Equipe universitária de basquetebol.",
                false,
                "Não há seletiva cadastrada no momento."
        ));

        equipes.add(new Equipe(
                "Equipe de Handebol",
                "Handebol",
                "Equipe universitária de handebol.",
                false,
                "Não há seletiva cadastrada no momento."
        ));

        equipes.add(new Equipe(
                "Equipe de Atletismo",
                "Atletismo",
                "Equipe voltada às modalidades de atletismo.",
                true,
                "Consulte a Atlética para informações sobre a próxima seletiva."
        ));
    }

    // Método READ - Consulta e informa dados.
    public List<Equipe> listarTodas() {
        return new ArrayList<>(equipes);
    }

    // Método READ - Consulta e informa dados.
    public List<Equipe> filtrar(String pesquisa, String filtroSeletiva) {
        String termo = pesquisa == null ? "" : pesquisa.trim().toLowerCase(Locale.ROOT);
        List<Equipe> resultado = new ArrayList<>();

        for (Equipe equipe : equipes) {
            boolean correspondePesquisa = equipe.getNome().toLowerCase(Locale.ROOT).contains(termo)
                    || equipe.getModalidade().toLowerCase(Locale.ROOT).contains(termo)
                    || equipe.getDescricao().toLowerCase(Locale.ROOT).contains(termo);
            boolean correspondeFiltro = true;

            if ("Com seletiva".equals(filtroSeletiva)) {
                correspondeFiltro = equipe.isPossuiSeletiva();
            } else if ("Sem seletiva".equals(filtroSeletiva)) {
                correspondeFiltro = !equipe.isPossuiSeletiva();
            }

            if (correspondePesquisa && correspondeFiltro) {
                resultado.add(equipe);
            }
        }

        return resultado;
    }
}
