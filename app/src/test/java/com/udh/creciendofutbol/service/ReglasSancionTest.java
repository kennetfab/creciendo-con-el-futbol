package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.udh.creciendofutbol.model.Evento;
import com.udh.creciendofutbol.model.Partido;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReglasSancionTest {

    private Evento ev(int partido, String tipo) {
        return new Evento(partido, 5, tipo, 10);
    }

    private Partido partido(int id, String local, String visitante, String fecha) {
        Partido p = new Partido(local, visitante, "Cancha", fecha, "10:00", false);
        p.setId(id);
        p.setJugado(true);
        return p;
    }

    @Test
    public void rojaEnPartidoAnterior_suspende() {
        assertTrue(ReglasSancion.suspendido(Collections.singletonList(ev(1, Evento.ROJA)), 1));
    }

    @Test
    public void rojaDeUnPartidoMasViejo_noSuspende() {
        assertFalse(ReglasSancion.suspendido(Collections.singletonList(ev(1, Evento.ROJA)), 2));
    }

    @Test
    public void sinPartidoAnterior_noSuspende() {
        assertFalse(ReglasSancion.suspendido(Collections.singletonList(ev(1, Evento.ROJA)), -1));
    }

    @Test
    public void dosAmarillas_noSuspende() {
        assertFalse(ReglasSancion.suspendido(
                Arrays.asList(ev(1, Evento.AMARILLA), ev(2, Evento.AMARILLA)), 2));
    }

    @Test
    public void terceraAmarillaEnElAnterior_suspende() {
        assertTrue(ReglasSancion.suspendido(Arrays.asList(
                ev(1, Evento.AMARILLA), ev(2, Evento.AMARILLA), ev(3, Evento.AMARILLA)), 3));
    }

    @Test
    public void suspensionYaCumplida_noSuspende() {
        assertFalse(ReglasSancion.suspendido(Arrays.asList(
                ev(1, Evento.AMARILLA), ev(2, Evento.AMARILLA), ev(3, Evento.AMARILLA)), 4));
    }

    @Test
    public void partidoAnterior_devuelveElMasReciente() {
        List<Partido> todos = Arrays.asList(
                partido(1, "A", "B", "10/11/2026"),
                partido(2, "C", "A", "12/11/2026"),
                partido(3, "B", "C", "15/11/2026"));
        assertEquals(2, ReglasSancion.partidoAnterior("A", null, todos));
        assertEquals(1, ReglasSancion.partidoAnterior("A", todos.get(1), todos));
        assertEquals(-1, ReglasSancion.partidoAnterior("A", todos.get(0), todos));
    }
}