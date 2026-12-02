package Controller;

import Model.Monitoria;

import java.util.ArrayList;
import java.util.List;

// Classe de controle das monitorias acadêmicas.
public class MonitoriaController {
    // Atributos.
    private static final MonitoriaController instancia = new MonitoriaController();

    private final List<Monitoria> monitorias;

    // Construtor.
    private MonitoriaController() {
        monitorias = new ArrayList<>();
    }

    // Método READ - Consulta e informa dados.
    public static MonitoriaController getInstancia() {
        return instancia;
    }

    // Método CREATE - Cadastra ou registra informações.
    public Monitoria cadastrar(String autorEmail, String autorNome, String disciplina, String titulo, String descricao, String modalidade, String localOuLink) {
        Monitoria monitoria = new Monitoria(autorEmail, autorNome, disciplina, titulo, descricao, modalidade, localOuLink);

        monitorias.add(monitoria);

        return monitoria;
    }

    // Método READ - Consulta e informa dados.
    public List<Monitoria> listarTodas() {
        List<Monitoria> resultado = new ArrayList<>(monitorias);

        // Mostra primeiro as monitorias cadastradas mais recentemente.
        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(j).getDataCriacao().isAfter(resultado.get(i).getDataCriacao())) {
                    Monitoria temporaria = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temporaria);
                }
            }
        }

        return resultado;
    }

    // Método READ - Consulta e informa dados.
    public Monitoria buscarPorId(String id) {
        for (Monitoria monitoria : monitorias) {
            if (monitoria.getId().equals(id)) {
                return monitoria;
            }
        }

        return null;
    }

    // Método UPDATE - Atualiza informações.
    public boolean editar(String id, String autorEmail, String disciplina, String titulo, String descricao, String modalidade, String localOuLink) {
        Monitoria monitoria = buscarPorId(id);

        if (monitoria == null || !monitoria.getAutorEmail().equals(autorEmail)) {
            return false;
        }

        monitoria.setDisciplina(disciplina);
        monitoria.setTitulo(titulo);
        monitoria.setDescricao(descricao);
        monitoria.setModalidade(modalidade);
        monitoria.setLocalOuLink(localOuLink);

        return true;
    }

    // Método DELETE - Exclui ou remove informações.
    public boolean excluir(String id, String autorEmail) {
        Monitoria monitoria = buscarPorId(id);

        if (monitoria == null || !monitoria.getAutorEmail().equals(autorEmail)) {
            return false;
        }

        return monitorias.remove(monitoria);
    }
}
