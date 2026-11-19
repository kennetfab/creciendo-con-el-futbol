package com.udh.creciendofutbol.service;

import java.util.List;

public class ReglasJugador {

    public static final int MAX_JUGADORES = 15;
    public static final int MIN_EDAD = 5;
    public static final int MIN_NOMBRE = 3;

    private ReglasJugador() { }

    public static String validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre del jugador es obligatorio";
        }
        String limpio = nombre.trim();
        if (limpio.length() < MIN_NOMBRE) {
            return "El nombre debe tener al menos " + MIN_NOMBRE + " caracteres";
        }
        for (char c : limpio.toCharArray()) {
            if (Character.isDigit(c)) {
                return "El nombre del jugador no puede tener números";
            }
        }
        return null;
    }

    public static String validarDorsal(int dorsal, List<Integer> usados) {
        if (dorsal < 1 || dorsal > 99) {
            return "El dorsal debe estar entre 1 y 99";
        }
        if (usados.contains(dorsal)) {
            return "El dorsal " + dorsal + " ya está en uso en este equipo";
        }
        return null;
    }

    public static String validarEdad(int edad, String categoria) {
        if (edad < MIN_EDAD) {
            return "La edad mínima es " + MIN_EDAD + " años";
        }
        int limite = limiteDeCategoria(categoria);
        if (limite > 0 && edad > limite) {
            return "La edad (" + edad + ") supera el límite de la categoría "
                    + categoria + " (" + limite + " años)";
        }
        return null;
    }

    public static String validarCupo(int jugadoresActuales) {
        if (jugadoresActuales >= MAX_JUGADORES) {
            return "El equipo ya tiene el máximo de " + MAX_JUGADORES + " jugadores";
        }
        return null;
    }

    public static int limiteDeCategoria(String categoria) {
        if (categoria == null) {
            return 0;
        }
        String digitos = categoria.replaceAll("\\D", "");
        if (digitos.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(digitos);
    }
}