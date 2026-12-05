package br.edu.insper.desagil.ps.streaming;

import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private List<Midia> midias;

    public Catalogo() {
        this.midias = new ArrayList<>();
    }

    public void adiciona(Midia midia) {
        midias.add(midia);
    }

    public List<Midia> busca(String trecho) {
        List<Midia> resultado = new ArrayList<>();
        for (Midia midia : midias) {
            if (midia.getTitulo().contains(trecho)) {
                resultado.add(midia);
            }
        }
        return resultado;
    }

    public Midia maisBemAvaliada() {
        Midia melhor = null;
        for (Midia midia : midias) {
            if (melhor == null || midia.media() > melhor.media()) {
                melhor = midia;
            }
        }
        return melhor;
    }
}
