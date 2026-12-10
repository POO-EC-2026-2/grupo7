package src.Controller;

// Model.
import src.Model.Usuario;

// JavaFX.
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

// Classe de controle da tela login.
public class TelaLoginController {
    // Atributo que armazena o usuário atualmente logado.
    private static Usuario usuarioLogado;

    /* ATRIBUTOS DO FXML. */

    @FXML private TextField campoEmail;
    @FXML private PasswordField campoSenha;

    @FXML private Label mensagemErro;

    // Controller compartilhado para manter os usuários cadastrados.
    private static UsuarioController usuarioController = new UsuarioController();

    @FXML private void realizarLogin() {
        String email = campoEmail.getText().trim();
        String senha = campoSenha.getText();

        if (email.isEmpty() || senha.isEmpty()) {
            mensagemErro.setText("Preencha todos os campos.");
            return;
        }

        Usuario usuario = usuarioController.autenticarUsuario(email, senha);

        if (usuario != null) {
            usuarioLogado = usuario;

            mensagemErro.setText("");

            abrirTela("/src/View/TelaPrincipal.fxml", "CampusHub", "Erro ao abrir a tela principal.");
        } else {
            mensagemErro.setText("E-mail ou senha incorretos.");
        }
    }

    @FXML private void abrirCadastro() {
        abrirTela("/src/View/TelaCadastro.fxml", "Cadastro - CampusHub", "Não foi possível abrir o cadastro.");
    }

    // Abre outra tela e mantém o tamanho padrão da janela do aplicativo.
    private void abrirTela(String caminho, String titulo, String mensagemFalha) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminho));
            Parent tela = loader.load();
            Stage stage = (Stage) campoEmail.getScene().getWindow();
            stage.setScene(new Scene(tela, 390, 844));
            stage.setTitle(titulo);
            stage.show();
        } catch (Exception e) {
            mensagemErro.setText(mensagemFalha);
            e.printStackTrace();
        }
    }

    // Retorna o controller responsável pelos usuários cadastrados.
    public static UsuarioController getUsuarioController() {
        return usuarioController;
    }

    // Retorna o usuário que está logado atualmente.
    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    // Encerra a sessão do usuário atual.
    public static void encerrarSessao() {
        usuarioLogado = null;
    }
}
