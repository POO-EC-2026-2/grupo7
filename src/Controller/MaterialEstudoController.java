package Controller;

import Model.MaterialEstudo;
import Model.MaterialEstudo.Tipo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Classe de controle dos materiais de estudo.
public class MaterialEstudoController {
    // Atributos.
    private static final MaterialEstudoController instancia = new MaterialEstudoController();

    private final List<MaterialEstudo> materiais = new ArrayList<>();

    // Construtor.
    private MaterialEstudoController() {
    }

    // Método READ - Consulta e informa dados.
    public static MaterialEstudoController getInstancia() {
        return instancia;
    }

    // Método CREATE - Cadastra ou registra informações.
    public MaterialEstudo cadastrar(String autorEmail, String autorNome, String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        validarDados(autorEmail, autorNome, titulo, disciplina, tipo);

        MaterialEstudo material = new MaterialEstudo(autorEmail.trim(), autorNome.trim(), titulo.trim(), limpar(descricao), disciplina.trim(), tipo, limpar(link));

        materiais.add(material);

        return material;
    }

    // Método READ - Consulta e informa dados.
    public List<MaterialEstudo> listarTodos() {
        List<MaterialEstudo> resultado = new ArrayList<>(materiais);
        ordenarPorData(resultado);
        return resultado;
    }

    // Método READ - Consulta e informa dados.
    public MaterialEstudo buscarPorId(String id) {
        if (id == null) {
            return null;
        }

        for (MaterialEstudo material : materiais) {
            if (material.getId().equals(id)) {
                return material;
            }
        }

        return null;
    }

    // Método READ - Consulta e informa dados.
    public List<MaterialEstudo> pesquisar(String busca, String disciplina, Tipo tipo) {
        String termo = busca == null ? "" : busca.trim().toLowerCase(Locale.ROOT);
        String disciplinaFiltro = disciplina == null ? "" : disciplina.trim().toLowerCase(Locale.ROOT);
        List<MaterialEstudo> resultado = new ArrayList<>();

        for (MaterialEstudo material : materiais) {
            boolean correspondeBusca = termo.isEmpty()
                    || material.getTitulo().toLowerCase(Locale.ROOT).contains(termo)
                    || material.getDisciplina().toLowerCase(Locale.ROOT).contains(termo);
            boolean correspondeDisciplina = disciplinaFiltro.isEmpty()
                    || material.getDisciplina().toLowerCase(Locale.ROOT).equals(disciplinaFiltro);
            boolean correspondeTipo = tipo == null || material.getTipo() == tipo;

            if (correspondeBusca && correspondeDisciplina && correspondeTipo) {
                resultado.add(material);
            }
        }

        ordenarPorData(resultado);
        return resultado;
    }

    // Método auxiliar.
    private void ordenarPorData(List<MaterialEstudo> lista) {
        for (int i = 0; i < lista.size(); i++) {
            for (int j = i + 1; j < lista.size(); j++) {
                if (lista.get(j).getDataCriacao().isAfter(lista.get(i).getDataCriacao())) {
                    MaterialEstudo temporario = lista.get(i);
                    lista.set(i, lista.get(j));
                    lista.set(j, temporario);
                }
            }
        }
    }

    // Método UPDATE - Atualiza informações.
    public boolean editar(String id, String emailUsuario, String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        MaterialEstudo material = buscarPorId(id);

        if (material == null) {
            return false;
        }

        if (!material.getAutorEmail().equalsIgnoreCase(emailUsuario)) {
            throw new IllegalStateException("Somente o autor pode editar este material.");
        }

        validarDados(emailUsuario, material.getAutorNome(), titulo, disciplina, tipo);

        material.atualizarDados(titulo.trim(), limpar(descricao), disciplina.trim(), tipo, limpar(link));

        return true;
    }

    // Método DELETE - Exclui ou remove informações.
    public boolean excluir(String id, String emailUsuario) {
        MaterialEstudo material = buscarPorId(id);

        if (material == null) {
            return false;
        }

        if (!material.getAutorEmail().equalsIgnoreCase(emailUsuario)) {
            throw new IllegalStateException("Somente o autor pode excluir este material.");
        }

        materiais.remove(material);
        return true;
    }

    // Método auxiliar.
    private void validarDados(String email, String nome, String titulo, String disciplina, Tipo tipo) {
        if (email == null || email.isBlank() || nome == null || nome.isBlank() || titulo == null || titulo.isBlank() || disciplina == null || disciplina.isBlank() || tipo == null) {
            throw new IllegalArgumentException("Preencha os campos obrigatórios.");
        }
    }

    // Método auxiliar.
    private String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
