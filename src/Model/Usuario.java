package src.Model;

import java.util.ArrayList;
import java.util.List;

// Classe de conta de estudante no CampusHub.
public class Usuario {
    // Atributos do usuário.
    private String nome;
    private String email;
    private String senha;
    private String universidade;
    private String curso;
    private List<String> interesses;
    private String fotoPerfilPath;

    // Construtor com informações básicas do usuário.
    public Usuario(String nome, String universidade, String curso, List<String> interesses) {
        this(nome, null, null, universidade, curso, interesses);
    }

    // Construtor com todas as informações principais do usuário.
    public Usuario(String nome, String email, String senha, String universidade, String curso, List<String> interesses) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.universidade = universidade;
        this.curso = curso;
        this.interesses = interesses == null ? new ArrayList<>() : new ArrayList<>(interesses);
    }

    // Getter do nome do usuário.
    public String getNome() {
        return nome;
    }

    // Getter do email do usuário.
    public String getEmail() {
        return email;
    }

    // Getter da senha do usuário.
    public String getSenha() {
        return senha;
    }

    // Getter da universidade do usuário.
    public String getUniversidade() {
        return universidade;
    }

    // Getter do curso do usuário.
    public String getCurso() {
        return curso;
    }

    // Getter dos interesses do usuário.
    public List<String> getInteresses() {
        return new ArrayList<>(interesses);
    }

    // Getter da foto de perfil do usuário.
    public String getFotoPerfilPath() {
        return fotoPerfilPath;
    }

    // Setter do nome do usuário.
    public void setNome(String nome) {
        this.nome = nome;
    }

    // Setter do email do usuário.
    public void setEmail(String email) {
        this.email = email;
    }

    // Setter da senha do usuário.
    public void setSenha(String senha) {
        this.senha = senha;
    }

    // Setter da universidade do usuário.
    public void setUniversidade(String universidade) {
        this.universidade = universidade;
    }

    // Setter do curso do usuário.
    public void setCurso(String curso) {
        this.curso = curso;
    }

    // Setter dos interesses do usuário.
    public void setInteresses(List<String> interesses) {
        this.interesses = interesses == null ? new ArrayList<>() : new ArrayList<>(interesses);
    }

    // Setter da foto de perfil do usuário.
    public void setFotoPerfilPath(String fotoPerfilPath) {
        this.fotoPerfilPath = fotoPerfilPath;
    }
}
