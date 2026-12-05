package br.edu.insper.desagil.ps.streaming;

public class Filme extends Midia {
    private String diretor;
    private int minutos;

    public Filme(String titulo, int ano, String diretor, int minutos) {
        super(titulo, ano);
        this.diretor = diretor;
        this.minutos = minutos;
    }

    public String getDiretor() {
        return diretor;
    }

    @Override
    public int duracao() {
        return minutos;
    }
}
