package com.udh.creciendofutbol.service;

public class ReglasEvento {

    public static final int MIN_MINUTO = 1;
    public static final int MAX_MINUTO = 120;

    private ReglasEvento() { }

    public static String validarPartidoJugado(boolean jugado) {
        if (!jugado) {
            return "Primero registra el resultado del partido";
        }
        return null;
    }

    public static String validarMinuto(int minuto) {
        if (minuto < MIN_MINUTO || minuto > MAX_MINUTO) {
            return "El minuto debe estar entre " + MIN_MINUTO + " y " + MAX_MINUTO;
        }
        return null;
    }

    public static String validarGol(int golesDelEquipo, int golesYaAsignados) {
        if (golesYaAsignados >= golesDelEquipo) {
            return "El equipo anotó " + golesDelEquipo
                    + " gol(es) en este partido y ya están todos asignados";
        }
        return null;
    }
}