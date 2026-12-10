package src.Controller;

// Model.
import src.Model.Usuario;

// JavaFX.
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

// Data e coleções.
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

// Classe de controle da tela perfil.
public class TelaPerfilController {
    /* ATRIBUTOS DO FXML. */

    @FXML private TextField campoNome;
    @FXML private TextField campoEmail;
    @FXML private TextField campoUniversidade;
    @FXML private TextField campoCurso;
    @FXML private TextArea campoInteresses;

    @FXML private Label mensagem;
    @FXML private ImageView imagemPerfil;
    @FXML private Label placeholderFoto;

    // Barra inferior.
    @FXML private VBox navInicio;
    @FXML private VBox navEventos;
    @FXML private VBox navGrupos;
    @FXML private VBox navPerfil;

    private Usuario usuarioLogado;

    // Inicialização.
    @FXML public void initialize() {
        usuarioLogado = TelaLoginController.getUsuarioLogado();

        configurarImagemPerfil();

        if (usuarioLogado == null) {
            mensagem.setText("Nenhum usuário está conectado.");
            return;
        }

        carregarDados();
        configurarNavegacao();
    }

    private void configurarImagemPerfil() {
        imagemPerfil.setFitWidth(110);
        imagemPerfil.setFitHeight(110);
        imagemPerfil.setPreserveRatio(false);

        imagemPerfil.setClip(new Circle(55, 55, 55));
        imagemPerfil.setVisible(false);

        placeholderFoto.setVisible(true);
    }

    private void carregarDados() {
        campoNome.setText(usuarioLogado.getNome());
        campoEmail.setText(usuarioLogado.getEmail());
        campoUniversidade.setText(usuarioLogado.getUniversidade());
        campoCurso.setText(usuarioLogado.getCurso());

        List<String> interesses = usuarioLogado.getInteresses();

        if (interesses != null) {
            campoInteresses.setText(String.join(", ", interesses));
        }

        carregarFotoPerfil();
    }

    private void carregarFotoPerfil() {
        String caminho = usuarioLogado.getFotoPerfilPath();

        if (caminho == null || caminho.isBlank()) {
            mostrarPlaceholderFoto();
            return;
        }

        File arquivo = new File(caminho);

        if (!arquivo.exists()) {
            mostrarPlaceholderFoto();
            return;
        }

        try {
            Image imagem = new Image(arquivo.toURI().toString());

            if (imagem.isError()) {
                mostrarPlaceholderFoto();
                return;
            }

            imagemPerfil.setImage(imagem);
            imagemPerfil.setVisible(true);
            placeholderFoto.setVisible(false);

        } catch (Exception e) {
            mostrarPlaceholderFoto();
        }
    }

    private void mostrarPlaceholderFoto() {
        imagemPerfil.setImage(null);
        imagemPerfil.setVisible(false);
        placeholderFoto.setVisible(true);
    }

    @FXML private void selecionarFoto() {
        if (usuarioLogado == null) {
            mensagem.setText("Nenhum usuário está conectado.");
            return;
        }

        FileChooser seletor = new FileChooser();

        seletor.setTitle("Selecionar foto de perfil");

        seletor.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter(
                "Imagens",
                "*.png",
                "*.jpg",
                "*.jpeg",
                "*.gif"
            )
        );

        File arquivoSelecionado = seletor.showOpenDialog(
            imagemPerfil.getScene().getWindow()
        );

        if (arquivoSelecionado == null) {
            return;
        }

        try {
            Path pastaDestino = Paths.get("fotos_perfil");
            Files.createDirectories(pastaDestino);

            String extensao = obterExtensao(arquivoSelecionado.getName());

            String identificador = usuarioLogado.getEmail()
                .replaceAll("[^A-Za-z0-9]", "_");

            Path destino = pastaDestino.resolve(identificador + extensao);

            Files.copy(
                arquivoSelecionado.toPath(),
                destino,
                StandardCopyOption.REPLACE_EXISTING
            );

            usuarioLogado.setFotoPerfilPath(
                destino.toAbsolutePath().toString()
            );

            carregarFotoPerfil();

            mensagem.setText("Foto de perfil atualizada!");

        } catch (IOException e) {
            mensagem.setText("Não foi possível salvar a foto.");
            e.printStackTrace();
        }
    }

    private String obterExtensao(String nomeArquivo) {
        int ponto = nomeArquivo.lastIndexOf(".");

        if (ponto == -1) {
            return ".png";
        }

        return nomeArquivo.substring(ponto).toLowerCase();
    }

    @FXML private void salvarAlteracoes() {
        if (usuarioLogado == null) {
            mensagem.setText("Não foi possível identificar o usuário.");
            return;
        }

        String nome = campoNome.getText().trim();
        String email = campoEmail.getText().trim();
        String universidade = campoUniversidade.getText().trim();
        String curso = campoCurso.getText().trim();
        String textoInteresses = campoInteresses.getText();

        if (nome.isEmpty() || email.isEmpty() || universidade.isEmpty() || curso.isEmpty()) {
            mensagem.setText("Preencha todos os campos obrigatórios.");
            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            mensagem.setText("Digite um endereço de e-mail válido.");
            return;
        }

        List<String> interesses = new ArrayList<>();

        if (textoInteresses != null && !textoInteresses.isBlank()) {
            String[] listaInteresses = textoInteresses.split(",");

            for (String interesse : listaInteresses) {
                interesse = interesse.trim();

                if (!interesse.isEmpty() && !interesses.contains(interesse)) {
                    interesses.add(interesse);
                }
            }
        }

        // Guarda o email original antes de qualquer alteração.
        String emailAtual = usuarioLogado.getEmail();

        // Prepara um objeto com os novos dados.
        Usuario usuarioAtualizado = new Usuario(nome, email, null, universidade, curso, interesses);

        usuarioAtualizado.setFotoPerfilPath(usuarioLogado.getFotoPerfilPath());

        // Atualiza o registro existente no SQLite.
        boolean atualizado = TelaLoginController.getUsuarioController().atualizarPerfil(emailAtual, usuarioAtualizado);

        if (!atualizado) {
            mensagem.setText("Este e-mail já está cadastrado ou a conta não foi encontrada.");
            return;
        }

        // Atualiza também o objeto da sessão atual.
        usuarioLogado.setNome(nome);
        usuarioLogado.setEmail(email);
        usuarioLogado.setUniversidade(universidade);
        usuarioLogado.setCurso(curso);
        usuarioLogado.setInteresses(interesses);

        mensagem.setText("Perfil atualizado com sucesso!");
    }

    private void configurarNavegacao() {
        configurarItem(navInicio);
        configurarItem(navEventos);
        configurarItem(navGrupos);
        configurarItem(navPerfil);
    }

    private void configurarItem(VBox item) {
        item.setOnMouseEntered(e -> item.setOpacity(0.65));
        item.setOnMouseExited(e -> item.setOpacity(1.0));
        item.setStyle("-fx-cursor: hand;");
    }

    // Abrir início.
    @FXML private void abrirInicio() { navegarPara("/src/View/TelaPrincipal.fxml", "CampusHub - Início"); }
    // Abrir eventos.
    @FXML private void abrirEventos() { navegarPara("/src/View/TelaEventos.fxml", "CampusHub - Eventos"); }
    // Abrir grupos.
    @FXML private void abrirGrupos() { navegarPara("/src/View/TelaGrupos.fxml", "CampusHub - Grupos"); }
    // Abrir perfil.
    @FXML private void abrirPerfil() { /* Já está na tela de perfil. */ }

    @FXML private void sairDaConta() {
        TelaLoginController.encerrarSessao();
        navegarPara("/src/View/TelaLogin.fxml", "CampusHub - Login");
    }
    
    // Navega para outra tela.
    private void navegarPara(String caminho, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
            Parent root = loader.load();
            Stage stage = (Stage) navInicio.getScene().getWindow();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root, 390, 844));
            stage.show();
        } catch (IOException e) {
            mostrarErro("Não foi possível abrir a tela: " + titulo);
            e.printStackTrace();
        }
    }

    private void mostrarErro(String texto) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Erro");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);

        alerta.showAndWait();
    }
}
