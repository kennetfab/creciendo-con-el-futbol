package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Partido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReglasTabla {

    private ReglasTabla() { }

    /**
     * Calcula la tabla. Orden: puntos, diferencia de goles, goles a favor y nombre.
     * Solo cuentan los partidos con resultado registrado.
     */
    public static List<FilaPosicion> calcular(List<String> equipos, List<Partido> partidos) {
        Map<String, FilaPosicion> mapa = new LinkedHashMap<>();
        for (String e : equipos) {
            mapa.put(e, new FilaPosicion(e));
        }
        for (Partido p : partidos) {
            if (!p.isJugado()) {
                continue;
            }
            fila(mapa, p.getLocal()).registrar(p.getGolesLocal(), p.getGolesVisitante());
            fila(mapa, p.getVisitante()).registrar(p.getGolesVisitante(), p.getGolesLocal());
        }

        List<FilaPosicion> tabla = new ArrayList<>(mapa.values());
        Collections.sort(tabla, (a, b) -> {
            if (a.getPuntos() != b.getPuntos()) return b.getPuntos() - a.getPuntos();
            if (a.getDg() != b.getDg()) return b.getDg() - a.getDg();
            if (a.getGf() != b.getGf()) return b.getGf() - a.getGf();
            return a.getNombre().compareToIgnoreCase(b.getNombre());
        });
        return tabla;
    }

    private static FilaPosicion fila(Map<String, FilaPosicion> mapa, String nombre) {
        FilaPosicion f = mapa.get(nombre);
        if (f == null) {
            f = new FilaPosicion(nombre);   // equipo borrado que aún tiene partidos
            mapa.put(nombre, f);
        }
        return f;
    }
}