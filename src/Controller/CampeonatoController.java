package src.Controller;

import src.Model.Campeonato;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Classe de controle dos campeonatos da Atlética.
public class CampeonatoController {
    // Atributos.
    private static final CampeonatoController instancia = new CampeonatoController();

    private final ArrayList<Campeonato> campeonatos;

    // Construtor.
    private CampeonatoController() {
        campeonatos = new ArrayList<>();
        carregarDadosDemonstrativos();
    }

    // Método READ - Consulta e informa dados.
    public static CampeonatoController getInstancia() {
        return instancia;
    }

    // Método auxiliar.
    private void carregarDadosDemonstrativos() {
        campeonatos.add(new Campeonato(
                "Copa Universitária de Futsal",
                "Futsal",
                "Competição universitária entre equipes participantes.",
                "Calendário a definir",
                "Planejado"
        ));

        campeonatos.add(new Campeonato(
                "Torneio Universitário de Voleibol",
                "Voleibol",
                "Torneio de integração e competição entre equipes.",
                "Calendário a definir",
                "Planejado"
        ));

        campeonatos.add(new Campeonato(
                "Campeonato de Basquetebol",
                "Basquetebol",
                "Competição universitária de basquetebol.",
                "Calendário a definir",
                "Planejado"
        ));

        campeonatos.add(new Campeonato(
                "Jogos Universitários",
                "Multiesportivo",
                "Evento esportivo universitário com diferentes modalidades.",
                "Calendário a definir",
                "Planejado"
        ));

        campeonatos.add(new Campeonato(
                "Festival de Atletismo",
                "Atletismo",
                "Evento demonstrativo de competições de atletismo.",
                "Calendário a definir",
                "Planejado"
        ));
    }

    // Método READ - Consulta e informa dados.
    public List<Campeonato> listarTodos() {
        return new ArrayList<>(campeonatos);
    }

    // Método READ - Consulta e informa dados.
    public List<Campeonato> filtrar(String pesquisa, String status) {
        String termo = pesquisa == null ? "" : pesquisa.trim().toLowerCase(Locale.ROOT);
        List<Campeonato> resultado = new ArrayList<>();

        for (Campeonato campeonato : campeonatos) {
            boolean correspondePesquisa = campeonato.getNome().toLowerCase(Locale.ROOT).contains(termo)
                    || campeonato.getModalidade().toLowerCase(Locale.ROOT).contains(termo)
                    || campeonato.getDescricao().toLowerCase(Locale.ROOT).contains(termo);
            boolean correspondeStatus = status == null || status.equals("Todos")
                    || campeonato.getStatus().equals(status);

            if (correspondePesquisa && correspondeStatus) {
                resultado.add(campeonato);
            }
        }

        return resultado;
    }
}
