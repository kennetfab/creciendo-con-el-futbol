package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

public class ReglasJugadorTest {

    @Test
    public void nombreVacio_devuelveError() {
        assertNotNull(ReglasJugador.validarNombre(" "));
    }

    @Test
    public void nombreConNumeros_devuelveError() {
        assertEquals("El nombre del jugador no puede tener números",
                ReglasJugador.validarNombre("Juan7"));
    }

    @Test
    public void nombreValido_devuelveNull() {
        assertNull(ReglasJugador.validarNombre("Luis Pérez"));
    }

    @Test
    public void dorsalFueraDeRango_devuelveError() {
        assertNotNull(ReglasJugador.validarDorsal(0, Collections.<Integer>emptyList()));
        assertNotNull(ReglasJugador.validarDorsal(100, Collections.<Integer>emptyList()));
    }

    @Test
    public void dorsalRepetido_devuelveError() {
        assertEquals("El dorsal 10 ya está en uso en este equipo",
                ReglasJugador.validarDorsal(10, Arrays.asList(1, 10, 7)));
    }

    @Test
    public void dorsalLibre_devuelveNull() {
        assertNull(ReglasJugador.validarDorsal(9, Arrays.asList(1, 10, 7)));
    }

    @Test
    public void edadSuperaLaCategoria_devuelveError() {
        assertNotNull(ReglasJugador.validarEdad(14, "Sub-12"));
    }

    @Test
    public void edadDentroDeLaCategoria_devuelveNull() {
        assertNull(ReglasJugador.validarEdad(12, "Sub-12"));
        assertNull(ReglasJugador.validarEdad(9, "Sub-10"));
    }

    @Test
    public void edadMenorAlMinimo_devuelveError() {
        assertNotNull(ReglasJugador.validarEdad(4, "Sub-8"));
    }

    @Test
    public void equipoLleno_noPermiteMasJugadores() {
        assertNotNull(ReglasJugador.validarCupo(15));
        assertNull(ReglasJugador.validarCupo(14));
    }
}