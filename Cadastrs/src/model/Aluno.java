package model;

public class Aluno {
    private String cpf;
    private String nome;
    private int idade;
    private String ra;

    public Aluno() {}

    public Aluno(String cpf, String nome, int idade, String ra) {
        this.cpf = cpf;
        this.nome = nome;
        this.idade = idade;
        this.ra = ra;
    }

    // Getters e Setters
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }
}