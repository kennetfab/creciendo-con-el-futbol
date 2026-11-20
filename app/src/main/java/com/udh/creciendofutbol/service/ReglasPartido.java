package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Partido;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ReglasPartido {

    public static final int HORA_MIN = 8 * 60;     // 08:00
    public static final int HORA_MAX = 20 * 60;    // 20:00
    public static final int DURACION_MIN = 120;    // cada partido dura 2 horas

    private ReglasPartido() { }

    public static String validarEquipos(String local, String visitante) {
        if (local == null || local.trim().isEmpty()
                || visitante == null || visitante.trim().isEmpty()) {
            return "Debes elegir el equipo local y el visitante";
        }
        if (local.trim().equalsIgnoreCase(visitante.trim())) {
            return "El equipo local y el visitante deben ser distintos";
        }
        return null;
    }

    public static String validarCancha(String cancha) {
        if (cancha == null || cancha.trim().isEmpty()) {
            return "Debes elegir una cancha";
        }
        return null;
    }

    public static String validarFecha(String fecha, Date hoy) {
        if (fecha == null || !fecha.trim().matches("\\d{2}/\\d{2}/\\d{4}")) {
            return "La fecha debe tener el formato dd/mm/aaaa";
        }
        SimpleDateFormat f = new SimpleDateFormat("dd/MM/yyyy", Locale.US);
        f.setLenient(false);
        try {
            Date dia = f.parse(fecha.trim());
            Date hoySinHora = f.parse(f.format(hoy));
            if (dia.before(hoySinHora)) {
                return "La fecha no puede ser anterior a hoy";
            }
        } catch (ParseException e) {
            return "La fecha no existe en el calendario";
        }
        return null;
    }

    public static int minutos(String hora) {
        if (hora == null || !hora.trim().matches("\\d{2}:\\d{2}")) {
            return -1;
        }
        int h = Integer.parseInt(hora.trim().substring(0, 2));
        int m = Integer.parseInt(hora.trim().substring(3, 5));
        if (h > 23 || m > 59) {
            return -1;
        }
        return h * 60 + m;
    }

    public static String validarHora(String hora) {
        int min = minutos(hora);
        if (min < 0) {
            return "La hora debe tener el formato hh:mm (por ejemplo 15:30)";
        }
        if (min < HORA_MIN || min > HORA_MAX) {
            return "Los partidos se programan entre las 08:00 y las 20:00";
        }
        return null;
    }

    public static String validarDisponibilidad(String local, String visitante, String cancha,
                                               String fecha, String hora, List<Partido> existentes) {
        int nuevo = minutos(hora);
        for (Partido p : existentes) {
            if (!p.getFecha().equals(fecha.trim())) {
                continue;
            }
            int otro = minutos(p.getHora());
            if (Math.abs(nuevo - otro) >= DURACION_MIN) {
                continue;
            }
            if (p.getCancha().equalsIgnoreCase(cancha.trim())) {
                return "La cancha ya está ocupada a las " + p.getHora()
                        + " (cada partido dura 2 horas)";
            }
            if (juega(p, local)) {
                return "El equipo " + local.trim() + " ya tiene un partido a las " + p.getHora();
            }
            if (juega(p, visitante)) {
                return "El equipo " + visitante.trim() + " ya tiene un partido a las " + p.getHora();
            }
        }
        return null;
    }

    public static String clave(Partido p) {
        String f = p.getFecha();
        return f.substring(6, 10) + f.substring(3, 5) + f.substring(0, 2) + " " + p.getHora();
    }

    private static boolean juega(Partido p, String equipo) {
        String e = equipo.trim();
        return p.getLocal().equalsIgnoreCase(e) || p.getVisitante().equalsIgnoreCase(e);
    }
}