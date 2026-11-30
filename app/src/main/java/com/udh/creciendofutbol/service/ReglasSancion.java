package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Evento;
import com.udh.creciendofutbol.model.Partido;

import java.util.ArrayList;
import java.util.List;

public class ReglasSancion {

    public static final int AMARILLAS_PARA_SUSPENSION = 3;

    private ReglasSancion() { }

    /**
     * Un jugador está suspendido si en el partido anterior de su equipo vio una roja,
     * o si con la amarilla de ese partido completó un múltiplo de 3 amarillas.
     * La suspensión dura un partido.
     */
    public static boolean suspendido(List<Evento> eventos, int idPartidoAnterior) {
        if (idPartidoAnterior < 0) {
            return false;
        }
        int amarillas = 0;
        boolean amarillaEnAnterior = false;
        for (Evento e : eventos) {
            if (Evento.ROJA.equals(e.getTipo()) && e.getPartidoId() == idPartidoAnterior) {
                return true;
            }
            if (Evento.AMARILLA.equals(e.getTipo())) {
                amarillas++;
                if (e.getPartidoId() == idPartidoAnterior) {
                    amarillaEnAnterior = true;
                }
            }
        }
        return amarillaEnAnterior && amarillas % AMARILLAS_PARA_SUSPENSION == 0;
    }

    /**
     * Id del último partido jugado del equipo anterior al de referencia
     * (si referencia es null, el último partido jugado). -1 si no hay.
     */
    public static int partidoAnterior(String equipo, Partido referencia, List<Partido> todos) {
        Partido mejor = null;
        for (Partido q : todos) {
            if (!q.isJugado() || !juega(q, equipo)) {
                continue;
            }
            if (referencia != null
                    && ReglasPartido.clave(q).compareTo(ReglasPartido.clave(referencia)) >= 0) {
                continue;
            }
            if (mejor == null || ReglasPartido.clave(q).compareTo(ReglasPartido.clave(mejor)) > 0) {
                mejor = q;
            }
        }
        return mejor == null ? -1 : mejor.getId();
    }

    public static List<Evento> previos(List<Evento> eventos, List<Partido> todos, Partido referencia) {
        List<Evento> resultado = new ArrayList<>();
        for (Evento e : eventos) {
            for (Partido q : todos) {
                if (q.getId() == e.getPartidoId()) {
                    if (referencia == null
                            || ReglasPartido.clave(q).compareTo(ReglasPartido.clave(referencia)) < 0) {
                        resultado.add(e);
                    }
                    break;
                }
            }
        }
        return resultado;
    }

    private static boolean juega(Partido p, String equipo) {
        return p.getLocal().equalsIgnoreCase(equipo) || p.getVisitante().equalsIgnoreCase(equipo);
    }
}