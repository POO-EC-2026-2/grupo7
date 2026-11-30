package Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma conta de estudante no CampusHub.
 * Os atributos são privados e acessados por getters e setters (encapsulamento).
 */
public class Usuario {
    // Atributos do usuário
    private String nome;
    private String email;
    private String senha;
    private String universidade;
    private String curso;
    private List<String> interesses;
    private String fotoPerfilPath;

    // Construtor com informações básicas do usuário
    public Usuario(String nome, String universidade, String curso, List<String> interesses) {
        this(nome, null, null, universidade, curso, interesses);
    }

    // Construtor com todas as informações principais do usuário
    public Usuario(String nome, String email, String senha, String universidade, String curso, List<String> interesses) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.universidade = universidade;
        this.curso = curso;
        this.interesses = interesses == null ? new ArrayList<>() : new ArrayList<>(interesses);
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public String getUniversidade() {
        return universidade;
    }

    public String getCurso() {
        return curso;
    }

    public List<String> getInteresses() {
        // Devolve uma cópia para impedir que outra classe altere a lista interna diretamente.
        return new ArrayList<>(interesses);
    }

    public String getFotoPerfilPath() {
        return fotoPerfilPath;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    // Método utilizado para atualizar e-mail.
    public void setEmail(String email) {
        this.email = email;
    }

    // Método utilizado para atualizar senha.
    public void setSenha(String senha) {
        this.senha = senha;
    }

    // Método utilizado para atualizar universidade.
    public void setUniversidade(String universidade) {
        this.universidade = universidade;
    }

    // Método utilizado para atualizar curso.
    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Método utilizado para atualizar interesses.
    public void setInteresses(List<String> interesses) {
        this.interesses = interesses == null ? new ArrayList<>() : new ArrayList<>(interesses);
    }

    // Método utilizado para atualizar caminho da foto de perfil.
    public void setFotoPerfilPath(String fotoPerfilPath) {
        this.fotoPerfilPath = fotoPerfilPath;
    }
}
