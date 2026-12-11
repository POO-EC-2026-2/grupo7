package src.Controller;

import src.Model.NoticiaAtletica;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Classe de controle das notícias da Atlética.
public class NoticiaAtleticaController {
    // Atributos.
    private static final NoticiaAtleticaController instancia = new NoticiaAtleticaController();

    private final ArrayList<NoticiaAtletica> noticias;

    // Construtor.
    private NoticiaAtleticaController() {
        noticias = new ArrayList<>();
        carregarDadosDemonstrativos();
    }

    // Método READ - Consulta e informa dados.
    public static NoticiaAtleticaController getInstancia() {
        return instancia;
    }

    // Método auxiliar.
    private void carregarDadosDemonstrativos() {
        noticias.add(new NoticiaAtletica(
                "Bem-vindos à Atlética!",
                "Comunicado",
                "A Atlética é um espaço de integração, esporte e "
                + "convivência universitária. Acompanhe esta área "
                + "para ficar por dentro das novidades.",
                "19/11/2026",
                "Atlética"
        ));

        noticias.add(new NoticiaAtletica(
                "Novas atividades esportivas",
                "Esportes",
                "Estamos preparando atividades e oportunidades "
                + "para os estudantes participarem das modalidades "
                + "esportivas da universidade.",
                "19/11/2026",
                "Atlética"
        ));

        noticias.add(new NoticiaAtletica(
                "Fique atento às seletivas",
                "Seletivas",
                "Informações sobre seletivas, equipes e oportunidades "
                + "de participação serão divulgadas nesta seção.",
                "19/11/2026",
                "Atlética"
        ));

        noticias.add(new NoticiaAtletica(
                "Calendário esportivo",
                "Eventos",
                "Os próximos campeonatos e eventos esportivos "
                + "serão anunciados conforme a organização "
                + "da Atlética.",
                "19/11/2026",
                "Atlética"
        ));
    }

    // Método READ - Consulta e informa dados.
    public List<NoticiaAtletica> listarTodas() {
        return new ArrayList<>(noticias);
    }

    // Método READ - Consulta e informa dados.
    public List<NoticiaAtletica> filtrar(String pesquisa, String categoria) {
        String termo = pesquisa == null ? "" : pesquisa.trim().toLowerCase(Locale.ROOT);
        List<NoticiaAtletica> resultado = new ArrayList<>();

        for (NoticiaAtletica noticia : noticias) {
            boolean correspondePesquisa = noticia.getTitulo().toLowerCase(Locale.ROOT).contains(termo)
                    || noticia.getConteudo().toLowerCase(Locale.ROOT).contains(termo)
                    || noticia.getAutor().toLowerCase(Locale.ROOT).contains(termo);
            boolean correspondeCategoria = categoria == null || categoria.equals("Todas")
                    || noticia.getCategoria().equals(categoria);

            if (correspondePesquisa && correspondeCategoria) {
                resultado.add(noticia);
            }
        }

        return resultado;
    }
}
