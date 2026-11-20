package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReglasResultadoTest {

    private Date hoy() throws Exception {
        return new SimpleDateFormat("dd/MM/yyyy", Locale.US).parse("19/11/2026");
    }

    @Test
    public void golesNegativos_devuelveError() {
        assertNotNull(ReglasResultado.validarGoles(-1));
    }

    @Test
    public void golesMayoresAlMaximo_devuelveError() {
        assertNotNull(ReglasResultado.validarGoles(31));
    }

    @Test
    public void golesValidos_devuelveNull() {
        assertNull(ReglasResultado.validarGoles(0));
        assertNull(ReglasResultado.validarGoles(30));
    }

    @Test
    public void partidoFuturo_devuelveError() throws Exception {
        assertNotNull(ReglasResultado.validarFecha("20/11/2026", hoy()));
    }

    @Test
    public void partidoDeHoyOPasado_devuelveNull() throws Exception {
        assertNull(ReglasResultado.validarFecha("19/11/2026", hoy()));
        assertNull(ReglasResultado.validarFecha("10/11/2026", hoy()));
    }
}