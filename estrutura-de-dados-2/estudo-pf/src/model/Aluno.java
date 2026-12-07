package model;

public class Aluno {
    private int RA;
    private String nome;

    public Aluno(int rA, String nome) {
        RA = rA;
        this.nome = nome;
    }

    public int getRA() {
        return RA;
    }

    public void setRA(int rA) {
        RA = rA;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Aluno{RA=" + RA + ", nome='" + nome + "'}";
    }
}