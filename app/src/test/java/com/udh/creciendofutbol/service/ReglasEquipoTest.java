package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReglasEquipoTest {

    private final List<String> existentes = Arrays.asList("E.F.F Bernabeu", "Pavito Tarazona");

    @Test
    public void nombreVacio_devuelveError() {
        assertNotNull(ReglasEquipo.validarNombre("  ", Collections.emptyList()));
    }

    @Test
    public void nombreMuyCorto_devuelveError() {
        assertNotNull(ReglasEquipo.validarNombre("ab", Collections.emptyList()));
    }

    @Test
    public void nombreRepetido_ignoraMayusculas() {
        assertEquals("Ya existe un equipo con ese nombre",
                ReglasEquipo.validarNombre("pavito tarazona", existentes));
    }

    @Test
    public void nombreValido_noDevuelveError() {
        assertNull(ReglasEquipo.validarNombre("Real Kotosh", existentes));
    }

    @Test
    public void delegadoConNumeros_devuelveError() {
        assertNotNull(ReglasEquipo.validarDelegado("Carlos 123"));
    }

    @Test
    public void delegadoValido_noDevuelveError() {
        assertNull(ReglasEquipo.validarDelegado("Carlos Rojas"));
    }
}