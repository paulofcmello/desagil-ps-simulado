package br.edu.insper.desagil.ps.clinica;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class HorarioTest {
    @Test
    public void acima() {
        Horario h = new Horario(24, 60);
        assertEquals(23, h.getHora());
        assertEquals(59, h.getMinuto());
        assertEquals(1439, h.minutos());
    }
}
