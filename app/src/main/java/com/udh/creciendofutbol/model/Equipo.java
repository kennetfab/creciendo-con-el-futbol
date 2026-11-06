package com.udh.creciendofutbol.model;

public class Equipo {
    private final String nombre;
    private final String delegado;
    private final String categoria;
    private final int jugadores;

    public Equipo(String nombre, String delegado, String categoria, int jugadores) {
        this.nombre = nombre;
        this.delegado = delegado;
        this.categoria = categoria;
        this.jugadores = jugadores;
    }

    public String getNombre() { return nombre; }
    public String getDelegado() { return delegado; }
    public String getCategoria() { return categoria; }
    public int getJugadores() { return jugadores; }
}