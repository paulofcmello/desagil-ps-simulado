package br.edu.insper.desagil.ps.clinica;

public class Consulta {

    public Horario fim() {
        int total = inicio.minutos() + duracao;
        return new Horario(total / 60, total % 60);
    }
}
