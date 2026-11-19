package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;

import com.udh.creciendofutbol.model.Partido;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReglasTablaTest {

    private Partido jugado(String local, String visitante, int gl, int gv) {
        Partido p = new Partido(local, visitante, "Cancha", "19/11/2026", "10:00", false);
        p.setJugado(true);
        p.setGolesLocal(gl);
        p.setGolesVisitante(gv);
        return p;
    }

    @Test
    public void sinPartidos_todosEnCero() {
        List<FilaPosicion> t = ReglasTabla.calcular(Arrays.asList("A", "B"),
                Collections.<Partido>emptyList());
        assertEquals(2, t.size());
        assertEquals(0, t.get(0).getPuntos());
        assertEquals(0, t.get(0).getPj());
    }

    @Test
    public void victoria_da3PuntosAlGanador() {
        List<FilaPosicion> t = ReglasTabla.calcular(Arrays.asList("A", "B"),
                Collections.singletonList(jugado("A", "B", 2, 0)));
        assertEquals("A", t.get(0).getNombre());
        assertEquals(3, t.get(0).getPuntos());
        assertEquals(2, t.get(0).getDg());
        assertEquals(0, t.get(1).getPuntos());
        assertEquals(-2, t.get(1).getDg());
    }

    @Test
    public void empate_da1PuntoACadaEquipo() {
        List<FilaPosicion> t = ReglasTabla.calcular(Arrays.asList("A", "B"),
                Collections.singletonList(jugado("A", "B", 1, 1)));
        assertEquals(1, t.get(0).getPuntos());
        assertEquals(1, t.get(1).getPuntos());
        assertEquals("A", t.get(0).getNombre());
    }

    @Test
    public void partidoSinResultado_noCuenta() {
        Partido pendiente = new Partido("A", "B", "Cancha", "19/11/2026", "10:00", false);
        List<FilaPosicion> t = ReglasTabla.calcular(Arrays.asList("A", "B"),
                Collections.singletonList(pendiente));
        assertEquals(0, t.get(0).getPj());
        assertEquals(0, t.get(1).getPj());
    }

    @Test
    public void empateEnPuntos_desempataPorDiferenciaDeGoles() {
        List<Partido> partidos = new ArrayList<>();
        partidos.add(jugado("A", "C", 1, 0));
        partidos.add(jugado("B", "D", 5, 0));
        List<FilaPosicion> t = ReglasTabla.calcular(Arrays.asList("A", "B", "C", "D"), partidos);
        assertEquals("B", t.get(0).getNombre());
        assertEquals("A", t.get(1).getNombre());
        assertEquals("C", t.get(2).getNombre());
        assertEquals("D", t.get(3).getNombre());
    }
}