package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ReglasAccesoTest {

    @Test
    public void usuarioVacio_devuelveError() {
        assertNotNull(ReglasAcceso.validarCredenciales(" ", "clave"));
    }

    @Test
    public void claveVacia_devuelveError() {
        assertNotNull(ReglasAcceso.validarCredenciales("admin", ""));
    }

    @Test
    public void credencialesCompletas_devuelveNull() {
        assertNull(ReglasAcceso.validarCredenciales("admin", "admin123"));
    }

    @Test
    public void hash_esDeterministaYDe64Caracteres() {
        assertEquals(ReglasAcceso.hash("admin123"), ReglasAcceso.hash("admin123"));
        assertEquals(64, ReglasAcceso.hash("admin123").length());
        assertNotEquals(ReglasAcceso.hash("admin123"), ReglasAcceso.hash("Admin123"));
    }
}