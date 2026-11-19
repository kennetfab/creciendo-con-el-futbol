package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

public class ReglasCanchaTest {

    @Test
    public void nombreVacio_devuelveError() {
        assertNotNull(ReglasCancha.validarNombre(" ", Collections.<String>emptyList()));
    }

    @Test
    public void nombreMuyCorto_devuelveError() {
        assertNotNull(ReglasCancha.validarNombre("ab", Collections.<String>emptyList()));
    }

    @Test
    public void nombreRepetido_ignoraMayusculas() {
        assertNotNull(ReglasCancha.validarNombre("estadio heraclio tapia",
                Arrays.asList("Estadio Heraclio Tapia")));
    }

    @Test
    public void nombreValido_devuelveNull() {
        assertNull(ReglasCancha.validarNombre("Campo La Colectora",
                Arrays.asList("Estadio Heraclio Tapia")));
    }

    @Test
    public void direccionVacia_devuelveError() {
        assertNotNull(ReglasCancha.validarDireccion(""));
    }

    @Test
    public void direccionValida_devuelveNull() {
        assertNull(ReglasCancha.validarDireccion("Av. Universitaria 123"));
    }

    @Test
    public void capacidadFueraDeRango_devuelveError() {
        assertNotNull(ReglasCancha.validarCapacidad(5));
        assertNotNull(ReglasCancha.validarCapacidad(6000));
    }

    @Test
    public void capacidadValida_devuelveNull() {
        assertNull(ReglasCancha.validarCapacidad(300));
    }
}