package model;

public class Barbeiro extends Usuario {

    private String nome;

    public Barbeiro(String nome, String email, String senha) {
        super(email, senha);
        this.nome = nome;
    }

    @Override
    public String getInfo() {
        return "Barbeiro: " + nome + " | Email: " + email;
    }
}