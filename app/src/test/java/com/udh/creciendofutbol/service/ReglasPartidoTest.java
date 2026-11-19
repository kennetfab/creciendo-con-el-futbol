package com.udh.creciendofutbol.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import com.udh.creciendofutbol.model.Partido;

import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReglasPartidoTest {

    private Date hoy() throws Exception {
        return new SimpleDateFormat("dd/MM/yyyy", Locale.US).parse("19/11/2026");
    }

    private List<Partido> existente() {
        return Collections.singletonList(new Partido("Pavito Tarazona", "Juventud Pillco",
                "Estadio Heraclio Tapia", "20/11/2026", "10:00", false));
    }

    @Test
    public void equiposIguales_devuelveError() {
        assertNotNull(ReglasPartido.validarEquipos("Nilfrens Sports", "nilfrens sports"));
    }

    @Test
    public void equiposDistintos_devuelveNull() {
        assertNull(ReglasPartido.validarEquipos("Nilfrens Sports", "Amigos de balan"));
    }

    @Test
    public void canchaVacia_devuelveError() {
        assertNotNull(ReglasPartido.validarCancha(" "));
    }

    @Test
    public void fechaConFormatoInvalido_devuelveError() throws Exception {
        assertNotNull(ReglasPartido.validarFecha("2026-12-01", hoy()));
    }

    @Test
    public void fechaInexistente_devuelveError() throws Exception {
        assertNotNull(ReglasPartido.validarFecha("31/02/2027", hoy()));
    }

    @Test
    public void fechaPasada_devuelveError() throws Exception {
        assertNotNull(ReglasPartido.validarFecha("18/11/2026", hoy()));
    }

    @Test
    public void fechaDeHoyOFutura_devuelveNull() throws Exception {
        assertNull(ReglasPartido.validarFecha("19/11/2026", hoy()));
        assertNull(ReglasPartido.validarFecha("20/11/2026", hoy()));
    }

    @Test
    public void horaFueraDeHorario_devuelveError() {
        assertNotNull(ReglasPartido.validarHora("07:30"));
        assertNotNull(ReglasPartido.validarHora("20:30"));
    }

    @Test
    public void horaConFormatoInvalido_devuelveError() {
        assertNotNull(ReglasPartido.validarHora("8:30"));
        assertNotNull(ReglasPartido.validarHora("25:00"));
    }

    @Test
    public void horaValida_devuelveNull() {
        assertNull(ReglasPartido.validarHora("15:00"));
    }

    @Test
    public void canchaOcupada_devuelveError() {
        assertNotNull(ReglasPartido.validarDisponibilidad("Nilfrens Sports", "Amigos de balan",
                "estadio heraclio tapia", "20/11/2026", "11:00", existente()));
    }

    @Test
    public void equipoOcupado_devuelveError() {
        assertNotNull(ReglasPartido.validarDisponibilidad("Pavito Tarazona", "Amigos de balan",
                "Campo La Colectora", "20/11/2026", "10:30", existente()));
    }

    @Test
    public void mismaCanchaConDosHorasDeSeparacion_devuelveNull() {
        assertNull(ReglasPartido.validarDisponibilidad("Nilfrens Sports", "Amigos de balan",
                "Estadio Heraclio Tapia", "20/11/2026", "12:00", existente()));
    }
}