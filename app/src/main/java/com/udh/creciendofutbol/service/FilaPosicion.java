package com.udh.creciendofutbol.service;

public class FilaPosicion {

    private final String nombre;
    private int pj, pg, pe, pp, gf, gc, puntos;

    public FilaPosicion(String nombre) {
        this.nombre = nombre;
    }

    /** Suma un partido jugado: victoria 3 puntos, empate 1, derrota 0. */
    public void registrar(int golesFavor, int golesContra) {
        pj++;
        gf += golesFavor;
        gc += golesContra;
        if (golesFavor > golesContra) {
            pg++;
            puntos += 3;
        } else if (golesFavor == golesContra) {
            pe++;
            puntos += 1;
        } else {
            pp++;
        }
    }

    public String getNombre() { return nombre; }
    public int getPj() { return pj; }
    public int getPg() { return pg; }
    public int getPe() { return pe; }
    public int getPp() { return pp; }
    public int getGf() { return gf; }
    public int getGc() { return gc; }
    public int getDg() { return gf - gc; }
    public int getPuntos() { return puntos; }
}