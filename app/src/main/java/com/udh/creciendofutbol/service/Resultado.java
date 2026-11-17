package com.udh.creciendofutbol.service;

public class Resultado {

    private final boolean ok;
    private final String mensaje;

    private Resultado(boolean ok, String mensaje) {
        this.ok = ok;
        this.mensaje = mensaje;
    }

    public static Resultado exito() {
        return new Resultado(true, null);
    }

    public static Resultado error(String mensaje) {
        return new Resultado(false, mensaje);
    }

    public boolean esOk() { return ok; }
    public String getMensaje() { return mensaje; }
}