package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReglasCampeonatoTest {

    private final LocalDate hoy = LocalDate.of(2026, 11, 17);

    @Test
    public void nombreVacio_devuelveError() {
        assertNotNull(ReglasCampeonato.validarNombre("  ", Collections.<String>emptyList()));
    }

    @Test
    public void nombreMuyCorto_devuelveError() {
        assertNotNull(ReglasCampeonato.validarNombre("Co", Collections.<String>emptyList()));
    }

    @Test
    public void nombreRepetido_ignoraMayusculas() {
        List<String> existentes = Arrays.asList("Copa Huánuco");
        assertEquals("Ya existe un campeonato con ese nombre",
                ReglasCampeonato.validarNombre("copa huánuco", existentes));
    }

    @Test
    public void nombreValido_devuelveNull() {
        assertNull(ReglasCampeonato.validarNombre("Copa Verano", Arrays.asList("Copa Huánuco")));
    }

    @Test
    public void fechaVacia_devuelveError() {
        assertNotNull(ReglasCampeonato.validarFecha("", hoy));
    }

    @Test
    public void fechaConFormatoIncorrecto_devuelveError() {
        assertNotNull(ReglasCampeonato.validarFecha("2026-12-01", hoy));
    }

    @Test
    public void fechaInexistente_devuelveError() {
        assertNotNull(ReglasCampeonato.validarFecha("31/02/2027", hoy));
    }

    @Test
    public void fechaPasada_devuelveError() {
        assertEquals("La fecha de inicio no puede ser anterior a hoy",
                ReglasCampeonato.validarFecha("16/11/2026", hoy));
    }

    @Test
    public void fechaDeHoy_esValida() {
        assertNull(ReglasCampeonato.validarFecha("17/11/2026", hoy));
    }

    @Test
    public void fechaFutura_esValida() {
        assertNull(ReglasCampeonato.validarFecha("05/12/2026", hoy));
    }
}