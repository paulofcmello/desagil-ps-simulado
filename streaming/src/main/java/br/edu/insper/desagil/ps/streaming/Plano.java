package br.edu.insper.desagil.ps.streaming;

public class Plano {
    private String nome;
    private double preco;
    private int telas;

    public Plano(String nome, double preco, int telas) {
        this.nome = nome;
        this.preco = preco;
        this.telas = telas;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getTelas() {
        return telas;
    }

    public boolean permite(int telasEmUso) {
        return telasEmUso < telas;
    }
}
