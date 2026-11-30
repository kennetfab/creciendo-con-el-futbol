package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Evento;
import com.udh.creciendofutbol.model.EventoDao;
import com.udh.creciendofutbol.model.Jugador;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.model.PartidoDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EventoService {

    private final EventoDao dao;
    private final PartidoDao partidoDao;

    public EventoService(EventoDao dao, PartidoDao partidoDao) {
        this.dao = dao;
        this.partidoDao = partidoDao;
    }

    /** Solo los partidos con resultado admiten eventos. */
    public List<Partido> partidosJugados() {
        List<Partido> lista = new ArrayList<>();
        for (Partido p : partidoDao.obtenerTodos()) {
            if (p.isJugado()) {
                lista.add(p);
            }
        }
        Collections.sort(lista, (a, b) ->
                ReglasPartido.clave(a).compareTo(ReglasPartido.clave(b)));
        return lista;
    }

    public List<Jugador> jugadoresDelPartido(Partido p) {
        List<Jugador> lista = new ArrayList<>();
        agregarJugadores(lista, p.getLocal());
        agregarJugadores(lista, p.getVisitante());
        return lista;
    }

    public List<Evento> listar(int partidoId) {
        return dao.obtenerPorPartido(partidoId);
    }

    public String nombreJugador(int jugadorId) {
        Jugador j = dao.jugadorPorId(jugadorId);
        return j == null ? "(jugador eliminado)" : j.getNombre();
    }

    public Resultado registrar(int partidoId, int jugadorId, String tipo, String minutoTxt) {
        Partido p = partidoDao.obtenerPorId(partidoId);
        if (p == null) {
            return Resultado.error("El partido ya no existe");
        }
        String error = ReglasEvento.validarPartidoJugado(p.isJugado());
        if (error != null) {
            return Resultado.error(error);
        }
        Integer minuto = entero(minutoTxt);
        if (minuto == null) {
            return Resultado.error("El minuto debe ser un número entero");
        }
        error = ReglasEvento.validarMinuto(minuto);
        if (error != null) {
            return Resultado.error(error);
        }

        Jugador j = dao.jugadorPorId(jugadorId);
        if (j == null) {
            return Resultado.error("El jugador ya no existe");
        }
        Integer idLocal = dao.idEquipoPorNombre(p.getLocal());
        Integer idVisitante = dao.idEquipoPorNombre(p.getVisitante());
        boolean esLocal = idLocal != null && idLocal.intValue() == j.getEquipoId();
        boolean esVisitante = idVisitante != null && idVisitante.intValue() == j.getEquipoId();
        if (!esLocal && !esVisitante) {
            return Resultado.error("El jugador no pertenece a ninguno de los equipos del partido");
        }

        String equipo = esLocal ? p.getLocal() : p.getVisitante();
        List<Partido> todos = partidoDao.obtenerTodos();
        int anterior = ReglasSancion.partidoAnterior(equipo, p, todos);
        List<Evento> previos = ReglasSancion.previos(dao.obtenerPorJugador(jugadorId), todos, p);
        if (ReglasSancion.suspendido(previos, anterior)) {
            return Resultado.error("El jugador está suspendido para este partido");
        }

        if (Evento.GOL.equals(tipo)) {
            int golesEquipo = esLocal ? p.getGolesLocal() : p.getGolesVisitante();
            error = ReglasEvento.validarGol(golesEquipo, golesAsignados(partidoId, j.getEquipoId()));
            if (error != null) {
                return Resultado.error(error);
            }
        }

        dao.insertar(new Evento(partidoId, jugadorId, tipo, minuto));
        return Resultado.exito();
    }

    public void eliminar(Evento evento) {
        dao.eliminar(evento);
    }

    private int golesAsignados(int partidoId, int equipoId) {
        int total = 0;
        for (Evento e : dao.obtenerPorPartido(partidoId)) {
            if (!Evento.GOL.equals(e.getTipo())) {
                continue;
            }
            Jugador autor = dao.jugadorPorId(e.getJugadorId());
            if (autor != null && autor.getEquipoId() == equipoId) {
                total++;
            }
        }
        return total;
    }

    private void agregarJugadores(List<Jugador> lista, String equipo) {
        Integer id = dao.idEquipoPorNombre(equipo);
        if (id != null) {
            lista.addAll(dao.jugadoresDeEquipo(id));
        }
    }

    private Integer entero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            return null;
        }
    }
}