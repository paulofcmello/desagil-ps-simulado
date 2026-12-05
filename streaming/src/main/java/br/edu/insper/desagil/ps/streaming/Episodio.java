package br.edu.insper.desagil.ps.streaming;

public class Episodio {
    private int numero;
    private String titulo;
    private int minutos;

    public Episodio(int numero, String titulo, int minutos) {
        this.numero = numero;
        this.titulo = titulo;
        this.minutos = minutos;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getMinutos() {
        return minutos;
    }
}
