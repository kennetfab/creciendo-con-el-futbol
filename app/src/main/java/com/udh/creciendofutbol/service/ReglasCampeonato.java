package com.udh.creciendofutbol.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;

public class ReglasCampeonato {

    public static final int MIN_NOMBRE = 3;

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    private ReglasCampeonato() { }

    public static String validarNombre(String nombre, List<String> existentes) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre del campeonato es obligatorio";
        }
        String limpio = nombre.trim();
        if (limpio.length() < MIN_NOMBRE) {
            return "El nombre debe tener al menos " + MIN_NOMBRE + " caracteres";
        }
        for (String otro : existentes) {
            if (otro != null && otro.trim().equalsIgnoreCase(limpio)) {
                return "Ya existe un campeonato con ese nombre";
            }
        }
        return null;
    }

    public static String validarFecha(String fecha, LocalDate hoy) {
        if (fecha == null || fecha.trim().isEmpty()) {
            return "La fecha de inicio es obligatoria";
        }
        LocalDate inicio;
        try {
            inicio = LocalDate.parse(fecha.trim(), FORMATO);
        } catch (DateTimeParseException e) {
            return "La fecha debe ser válida y tener el formato dd/MM/aaaa";
        }
        if (inicio.isBefore(hoy)) {
            return "La fecha de inicio no puede ser anterior a hoy";
        }
        return null;
    }
}