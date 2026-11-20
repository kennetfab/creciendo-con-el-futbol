package com.udh.creciendofutbol.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ReglasResultado {

    public static final int MAX_GOLES = 30;

    private ReglasResultado() { }

    public static String validarGoles(int goles) {
        if (goles < 0 || goles > MAX_GOLES) {
            return "Los goles deben estar entre 0 y " + MAX_GOLES;
        }
        return null;
    }

    public static String validarFecha(String fechaPartido, Date hoy) {
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        f.setLenient(false);
        try {
            Date dia = f.parse(fechaPartido.trim());
            Date hoySinHora = f.parse(f.format(hoy));
            if (dia.after(hoySinHora)) {
                return "No se puede registrar el resultado de un partido que aún no se juega";
            }
        } catch (ParseException e) {
            return "La fecha del partido no es válida";
        }
        return null;
    }
}