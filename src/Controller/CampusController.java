package Controller;

import Model.Campus;

import java.util.ArrayList;

// Classe de controle dos campi cadastrados no CampusHub.
public class CampusController {
    // Atributos.
    private ArrayList<Campus> campi;

    // Compartilha a lista de campi entre as telas que usam o mapa.
    private static CampusController instancia;

    // Construtor.
    private CampusController() {
        campi = new ArrayList<>();

        // Cadastro inicial da UFG - Campus Samambaia
        Campus campusUFG = new Campus(
            "ufg-samambaia",
            "Universidade Federal de Goiás",
            "Campus Samambaia",
            "Campus localizado em Goiânia - GO.",
            "/imagens/Mapa_Campus_Samambaia.png"
        );

        campi.add(campusUFG);
    }

    // Método READ - Consulta e informa dados.
    public static CampusController getInstancia() {
        if (instancia == null) {
            instancia = new CampusController();
        }

        return instancia;
    }

    // Método CREATE - Cadastra ou registra informações.
    public boolean cadastrarCampus(Campus campus) {
        if (campus == null) {
            return false;
        }

        if (buscarCampusPorId(campus.getId()) != null) {
            return false;
        }

        campi.add(campus);

        return true;
    }

    // Método READ - Consulta e informa dados.
    public ArrayList<Campus> listarCampi() {
        return new ArrayList<>(campi);
    }

    // Método READ - Consulta e informa dados.
    public Campus buscarCampusPorId(String id) {
        if (id == null) {
            return null;
        }

        for (Campus campus : campi) {
            if (campus.getId().equals(id)) {
                return campus;
            }
        }

        return null;
    }

    // Método READ - Consulta e informa dados.
    public ArrayList<Campus> listarCampiDaUniversidade(String universidade) {
        ArrayList<Campus> resultado = new ArrayList<>();

        if (universidade == null) {
            return resultado;
        }

        for (Campus campus : campi) {
            if (campus.getUniversidade().equalsIgnoreCase(universidade.trim())) {
                resultado.add(campus);
            }
        }

        return resultado;
    }

    // Método UPDATE - Atualiza informações.
    public boolean atualizarCampus(String id, Campus novosDados) {
        Campus campus = buscarCampusPorId(id);

        if (campus == null || novosDados == null) {
            return false;
        }

        campus.setUniversidade(novosDados.getUniversidade());
        campus.setNome(novosDados.getNome());
        campus.setDescricao(novosDados.getDescricao());
        campus.setCaminhoImagem(novosDados.getCaminhoImagem());

        return true;
    }

    // Método DELETE - Exclui ou remove informações.
    public boolean excluirCampus(String id) {
        Campus campus = buscarCampusPorId(id);

        if (campus != null) {
            campi.remove(campus);

            return true;
        }

        return false;
    }

    // Método READ - Consulta e informa dados.
    public ArrayList<String> listarUniversidades() {
        return TelaLoginController.getUsuarioController().listarUniversidades();
    }
}
