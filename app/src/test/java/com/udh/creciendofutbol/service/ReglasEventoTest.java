package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ReglasEventoTest {

    @Test
    public void partidoSinResultado_devuelveError() {
        assertNotNull(ReglasEvento.validarPartidoJugado(false));
    }

    @Test
    public void partidoJugado_devuelveNull() {
        assertNull(ReglasEvento.validarPartidoJugado(true));
    }

    @Test
    public void minutoFueraDeRango_devuelveError() {
        assertNotNull(ReglasEvento.validarMinuto(0));
        assertNotNull(ReglasEvento.validarMinuto(121));
    }

    @Test
    public void minutoValido_devuelveNull() {
        assertNull(ReglasEvento.validarMinuto(1));
        assertNull(ReglasEvento.validarMinuto(90));
    }

    @Test
    public void golesYaAsignados_devuelveError() {
        assertNotNull(ReglasEvento.validarGol(2, 2));
        assertNotNull(ReglasEvento.validarGol(0, 0));
    }

    @Test
    public void golPendienteDeAsignar_devuelveNull() {
        assertNull(ReglasEvento.validarGol(2, 1));
    }
}