package br.edu.insper.desagil.ps.streaming;

import java.util.ArrayList;
import java.util.List;

public class Serie extends Midia {
    private int temporada;
    private List<Episodio> episodios;

    public Serie(String titulo, int ano, int temporada) {
        super(titulo, ano);
        this.temporada = temporada;
        this.episodios = new ArrayList<>();
    }

    public int getTemporada() {
        return temporada;
    }

    public void adicionaEpisodio(Episodio episodio) {
        episodios.add(episodio);
    }

    public int totalEpisodios() {
        return episodios.size();
    }

    @Override
    public int duracao() {
        int total = 0;
        for (Episodio episodio : episodios) {
            total += episodio.getMinutos();
        }
        return total;
    }

    @Override
    public String resumo() {
        return super.resumo() + " T" + temporada;
    }
}
