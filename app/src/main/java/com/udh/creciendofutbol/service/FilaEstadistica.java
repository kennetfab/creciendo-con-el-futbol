package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Evento;

public class FilaEstadistica {

    private final String nombre;
    private final String equipo;
    private int partidos, goles, amarillas, rojas;
    private boolean suspendido;

    public FilaEstadistica(String nombre, String equipo) {
        this.nombre = nombre;
        this.equipo = equipo;
    }

    public void sumarPartido() { partidos++; }

    public void sumarEvento(String tipo) {
        if (Evento.GOL.equals(tipo)) goles++;
        else if (Evento.AMARILLA.equals(tipo)) amarillas++;
        else if (Evento.ROJA.equals(tipo)) rojas++;
    }

    public void setSuspendido(boolean suspendido) { this.suspendido = suspendido; }

    public String getNombre() { return nombre; }
    public String getEquipo() { return equipo; }
    public int getPartidos() { return partidos; }
    public int getGoles() { return goles; }
    public int getAmarillas() { return amarillas; }
    public int getRojas() { return rojas; }
    public boolean isSuspendido() { return suspendido; }
}