package br.edu.insper.desagil.ps.streaming;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private Plano plano;
    private List<Midia> historico;

    public Usuario(String nome, String email, Plano plano) {
        this.nome = nome;
        this.email = email;
        this.plano = plano;
        this.historico = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Plano getPlano() {
        return plano;
    }

    public void setPlano(Plano plano) {
        this.plano = plano;
    }

    private boolean jaAssistiu(Midia midia) {
        return historico.contains(midia);
    }

    public void assiste(Midia midia) {
        if (!jaAssistiu(midia)) {
            historico.add(midia);
        }
    }

    public int minutosAssistidos() {
        int total = 0;
        for (Midia midia : historico) {
            total += midia.duracao();
        }
        return total;
    }
}
