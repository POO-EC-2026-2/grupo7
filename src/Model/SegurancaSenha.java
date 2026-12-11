package src.Model;

// Funcionalidades relacionadas a operações de digest criptográfico.
import java.security.MessageDigest;
// Geração de números e bytes aleatórios de maneira criptograficamente segura.
import java.security.SecureRandom;
// Interface que representa especificações de chaves.
import java.security.spec.KeySpec;
// Transformação de dados binários em texto.
import java.util.Base64;
// Produção de uma chave derivada a partir de uma especificação.
import javax.crypto.SecretKeyFactory;
// Representação dos parâmetros utilizados na geração da chave derivada baseada em senha.
import javax.crypto.spec.PBEKeySpec;

// Classe responsável pelas operações de segurança das senhas.
public class SegurancaSenha {
    // Constante de classe que define quantas iterações o algoritmo PBKDF2 deverá realizar.
    private static final int ITERACOES = 210000;
    // Constante de classe que define o tamanho do salt.
    private static final int TAMANHO_SALT = 16;
    // Constante de classe que define o tamanho do hash.
    private static final int TAMANHO_HASH = 256;
    // Constante de classe utilizado para gerar os salts.
    private static final SecureRandom RANDOM = new SecureRandom();

    // Construtor privado da Classe.
    private SegurancaSenha() {
    }

    // Método que produzirá um valor textual contendo o salt codificado.
    public static String gerarSalt() {
        byte[] salt = new byte[TAMANHO_SALT];
        RANDOM.nextBytes(salt);

        return Base64.getEncoder().encodeToString(salt);
    }

    // Método que produzirá uma String contendo o hash gerado.
    public static String gerarHash(String senha, String saltBase64) {
        if (senha == null || saltBase64 == null) {
            throw new IllegalArgumentException("Senha e salt são obrigatórios.");
        }

        byte[] salt = Base64.getDecoder().decode(saltBase64);
        char[] senhaCaracteres = senha.toCharArray();

        PBEKeySpec spec = new PBEKeySpec(senhaCaracteres, salt, ITERACOES, TAMANHO_HASH);

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new IllegalStateException("Erro ao gerar hash da senha.", e);
        } finally {
            spec.clearPassword();
            java.util.Arrays.fill(senhaCaracteres, '\0');
        }
    }

    // Método que verificará a senha.
    public static boolean verificarSenha(String senhaInformada, String hashArmazenado, String saltArmazenado) {
        if (senhaInformada == null || hashArmazenado == null || saltArmazenado == null) {
            return false;
        }

        String hashCalculado = gerarHash(senhaInformada, saltArmazenado);

        byte[] hash1 = Base64.getDecoder().decode(hashCalculado);
        byte[] hash2 = Base64.getDecoder().decode(hashArmazenado);

        return MessageDigest.isEqual(hash1, hash2);
    }
}
