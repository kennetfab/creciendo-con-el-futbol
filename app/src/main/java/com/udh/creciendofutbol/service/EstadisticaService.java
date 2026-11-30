package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.Evento;
import com.udh.creciendofutbol.model.EventoDao;
import com.udh.creciendofutbol.model.Jugador;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.model.PartidoDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EstadisticaService {

    private final EventoDao dao;
    private final PartidoDao partidoDao;

    public EstadisticaService(EventoDao dao, PartidoDao partidoDao) {
        this.dao = dao;
        this.partidoDao = partidoDao;
    }

    /** Goles, tarjetas y partidos de cada jugador, ordenados por goles. */
    public List<FilaEstadistica> estadisticas() {
        List<Partido> partidos = partidoDao.obtenerTodos();
        Map<Integer, String> equipos = new HashMap<>();
        for (Equipo e : dao.todosLosEquipos()) {
            equipos.put(e.getId(), e.getNombre());
        }

        List<FilaEstadistica> filas = new ArrayList<>();
        for (Jugador j : dao.todosLosJugadores()) {
            String equipo = equipos.get(j.getEquipoId());
            if (equipo == null) {
                equipo = "-";
            }
            FilaEstadistica fila = new FilaEstadistica(j.getNombre(), equipo);
            for (Partido p : partidos) {
                if (p.isJugado() && (p.getLocal().equalsIgnoreCase(equipo)
                        || p.getVisitante().equalsIgnoreCase(equipo))) {
                    fila.sumarPartido();
                }
            }
            List<Evento> eventos = dao.obtenerPorJugador(j.getId());
            for (Evento e : eventos) {
                fila.sumarEvento(e.getTipo());
            }
            int anterior = ReglasSancion.partidoAnterior(equipo, null, partidos);
            fila.setSuspendido(ReglasSancion.suspendido(
                    ReglasSancion.previos(eventos, partidos, null), anterior));
            filas.add(fila);
        }

        Collections.sort(filas, (a, b) -> {
            if (a.getGoles() != b.getGoles()) return b.getGoles() - a.getGoles();
            return a.getNombre().compareToIgnoreCase(b.getNombre());
        });
        return filas;
    }

    /** Jugadores que no pueden jugar el próximo partido de su equipo. */
    public List<FilaEstadistica> sancionados() {
        List<FilaEstadistica> lista = new ArrayList<>();
        for (FilaEstadistica f : estadisticas()) {
            if (f.isSuspendido()) {
                lista.add(f);
            }
        }
        return lista;
    }
}