package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Usuario;

public final class Sesion {

    private static Usuario actual;

    private Sesion() { }

    public static void iniciar(Usuario usuario) { actual = usuario; }

    public static void cerrar() { actual = null; }

    public static boolean activa() { return actual != null; }

    public static boolean esAdmin() {
        return actual != null && Usuario.ADMIN.equals(actual.getRol());
    }

    public static String nombre() { return actual == null ? "" : actual.getUsuario(); }

    public static String rol() { return actual == null ? "" : actual.getRol(); }
}