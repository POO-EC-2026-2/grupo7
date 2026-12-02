package Controller;

import Model.MaterialEstudo;
import Model.MaterialEstudo.Tipo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MaterialEstudoController {
    // Compartilha os dados em memória entre as telas durante a execução.
    private static final MaterialEstudoController instancia = new MaterialEstudoController();

    private final List<MaterialEstudo> materiais = new ArrayList<>();

    private MaterialEstudoController() {
    }

    public static MaterialEstudoController getInstancia() {
        return instancia;
    }

    // Cadastro
    public MaterialEstudo cadastrar(String autorEmail, String autorNome, String titulo, String descricao, String disciplina, Tipo tipo, String link) {
        validarDados(autorEmail, autorNome, titulo, disciplina, tipo);

        MaterialEstudo material = new MaterialEstudo(autorEmail.trim(), autorNome.trim(), titulo.trim(), limpar(descricao), disciplina.trim(), tipo, limpar(link));

        materiais.add(material);

        return material;
    }

    // Lista todos os materiais, dos mais recentes aos mais antigos
    public List<MaterialEstudo> listarTodos() {
        List<MaterialEstudo> resultado = new ArrayList<>(materiais);
        ordenarPorData(resultado);
        return resultado;
    }

    // Pesquisa por ID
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

    // Pesquisa e filtragem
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

    // Mantém os materiais mais recentes no início da lista.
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

    // Edição: somente o autor pode editar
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

    // Exclusão: somente o autor pode excluir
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

    // Método utilizado para verificar validar dados.
    private void validarDados(String email, String nome, String titulo, String disciplina, Tipo tipo) {
        if (email == null || email.isBlank() || nome == null || nome.isBlank() || titulo == null || titulo.isBlank() || disciplina == null || disciplina.isBlank() || tipo == null) {
            throw new IllegalArgumentException("Preencha os campos obrigatórios.");
        }
    }

    private String limpar(String valor) {
        return valor == null ? "" : valor.trim();
    }
}
