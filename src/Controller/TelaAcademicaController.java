package src.Controller;

// JavaFX.
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Classe de controle da tela academica.
public class TelaAcademicaController {
    /* ATRIBUTOS DO FXML. */

    @FXML private VBox cartaoMural;
    @FXML private VBox cartaoMonitorias;
    @FXML private VBox cartaoAgenda;
    @FXML private VBox cartaoMateriais;

    // Barra inferior.
    @FXML private VBox navInicio;
    @FXML private VBox navEventos;
    @FXML private VBox navGrupos;
    @FXML private VBox navPerfil;

    // Inicialização.
    @FXML private void initialize() {
        configurarHoverCartao(cartaoMural);
        configurarHoverCartao(cartaoMonitorias);
        configurarHoverCartao(cartaoAgenda);
        configurarHoverCartao(cartaoMateriais);

        configurarHoverNavegacao(navInicio);
        configurarHoverNavegacao(navEventos);
        configurarHoverNavegacao(navGrupos);
        configurarHoverNavegacao(navPerfil);
    }

    // Efeito hover dos cartões.
    private void configurarHoverCartao(VBox cartao) {
        String estiloOriginal = cartao.getStyle();

        cartao.setCursor(Cursor.HAND);

        cartao.setOnMouseEntered(event -> cartao.setStyle("-fx-background-color: #E5EBF4;" + "-fx-background-radius: 12px;" + "-fx-padding: 15px;"));

        cartao.setOnMouseExited(event -> cartao.setStyle(estiloOriginal));
    }

    // Efeito hover da navegação.
    private void configurarHoverNavegacao(VBox item) {
        item.setCursor(Cursor.HAND);

        item.setOnMouseEntered(event -> item.setOpacity(0.65));

        item.setOnMouseExited(event -> item.setOpacity(1.0));
    }

    // Navega para outra tela.
    private void navegarPara(String caminho, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
            Parent tela = loader.load();
            Stage stage = (Stage) navInicio.getScene().getWindow();
            stage.setScene(new Scene(tela, 390, 844));
            stage.setTitle(titulo);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Erro de navegação");
            alerta.setHeaderText("Não foi possível abrir a tela.");
            alerta.setContentText(e.toString());
            alerta.showAndWait();
        }
    }

    // Abrir início.
    @FXML private void abrirInicio() { navegarPara("/src/View/TelaPrincipal.fxml", "CampusHub"); }
    // Abrir eventos.
    @FXML private void abrirEventos() { navegarPara("/src/View/TelaEventos.fxml", "CampusHub - Eventos"); }
    // Abrir grupos.
    @FXML private void abrirGrupos() { navegarPara("/src/View/TelaGrupos.fxml", "CampusHub - Grupos"); }
    // Abrir perfil.
    @FXML private void abrirPerfil() { navegarPara("/src/View/TelaPerfil.fxml", "CampusHub - Perfil"); }
    // Abrir área acadêmica.
    @FXML private void abrirAcademico() { navegarPara("/src/View/TelaAcademica.fxml", "CampusHub - Acadêmico"); }
    // Abrir área da atlética.
    @FXML private void abrirAtletica() { navegarPara("/src/View/TelaAtletica.fxml", "CampusHub - Atlética"); }

    // Funcionalidades acadêmicas.
    @FXML private void abrirMural() { navegarPara("/src/View/TelaMural.fxml", "CampusHub - Mural Acadêmico"); }
    @FXML private void abrirMonitorias() { navegarPara("/src/View/TelaMonitorias.fxml", "CampusHub - Monitorias"); }
    @FXML private void abrirAgenda() { navegarPara("/src/View/TelaAgenda.fxml", "CampusHub - Agenda Acadêmica"); }
    @FXML private void abrirMateriais() { navegarPara("/src/View/TelaMateriais.fxml", "CampusHub - Materiais de Estudo"); }

    // Aviso temporário.
    private void mostrarEmDesenvolvimento(String modulo) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);

        alerta.setTitle("CampusHub");
        alerta.setHeaderText(modulo);
        alerta.setContentText("Esta funcionalidade está em desenvolvimento.");

        alerta.showAndWait();
    }
}
