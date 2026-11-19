package com.udh.creciendofutbol.service;

import java.util.List;

public class ReglasCancha {

    public static final int MIN_NOMBRE = 3;
    public static final int MIN_DIRECCION = 5;
    public static final int MIN_CAPACIDAD = 10;
    public static final int MAX_CAPACIDAD = 5000;

    private ReglasCancha() { }

    public static String validarNombre(String nombre, List<String> usados) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre de la cancha es obligatorio";
        }
        String limpio = nombre.trim();
        if (limpio.length() < MIN_NOMBRE) {
            return "El nombre debe tener al menos " + MIN_NOMBRE + " caracteres";
        }
        for (String usado : usados) {
            if (usado.trim().equalsIgnoreCase(limpio)) {
                return "Ya existe una cancha con el nombre " + limpio;
            }
        }
        return null;
    }

    public static String validarDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            return "La dirección es obligatoria";
        }
        if (direccion.trim().length() < MIN_DIRECCION) {
            return "La dirección debe tener al menos " + MIN_DIRECCION + " caracteres";
        }
        return null;
    }

    public static String validarCapacidad(int capacidad) {
        if (capacidad < MIN_CAPACIDAD || capacidad > MAX_CAPACIDAD) {
            return "La capacidad debe estar entre " + MIN_CAPACIDAD + " y " + MAX_CAPACIDAD;
        }
        return null;
    }
}