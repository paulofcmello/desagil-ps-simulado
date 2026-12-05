package br.edu.insper.desagil.ps.streaming;

import java.util.ArrayList;
import java.util.List;

public abstract class Midia {
    private String titulo;
    private int ano;
    private List<Integer> notas;

    public Midia(String titulo, int ano) {
        this.titulo = titulo;
        this.ano = ano;
        this.notas = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    private int limita(int nota) {
        if (nota < 0) {
            return 0;
        }
        if (nota > 5) {
            return 5;
        }
        return nota;
    }

    public void avalia(int nota) {
        notas.add(limita(nota));
    }

    public double media() {
        if (notas.isEmpty()) {
            return 0;
        }
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        return (double) soma / notas.size();
    }

    public String resumo() {
        return titulo + " (" + ano + ")";
    }

    public abstract int duracao();
}
