package com.udh.creciendofutbol.service;

import java.util.List;

public final class ReglasEquipo {

    public static final int MIN_NOMBRE = 3;

    private ReglasEquipo() { }

    public static String validarNombre(String nombre, List<String> existentes) {
        String n = nombre == null ? "" : nombre.trim();
        if (n.isEmpty()) {
            return "El nombre del equipo es obligatorio";
        }
        if (n.length() < MIN_NOMBRE) {
            return "El nombre debe tener al menos " + MIN_NOMBRE + " caracteres";
        }
        for (String otro : existentes) {
            if (otro.trim().equalsIgnoreCase(n)) {
                return "Ya existe un equipo con ese nombre";
            }
        }
        return null;
    }

    public static String validarDelegado(String delegado) {
        String d = delegado == null ? "" : delegado.trim();
        if (d.isEmpty()) {
            return "El nombre del delegado es obligatorio";
        }
        for (int i = 0; i < d.length(); i++) {
            if (Character.isDigit(d.charAt(i))) {
                return "El nombre del delegado no puede tener números";
            }
        }
        return null;
    }
}