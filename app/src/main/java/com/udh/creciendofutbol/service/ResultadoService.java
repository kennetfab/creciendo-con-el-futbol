package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.model.PartidoDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ResultadoService {

    private final PartidoDao dao;

    public ResultadoService(PartidoDao dao) {
        this.dao = dao;
    }

    /** Partidos ordenados por fecha y hora. */
    public List<Partido> listar() {
        List<Partido> lista = new ArrayList<>(dao.obtenerTodos());
        Collections.sort(lista, (a, b) ->
                ReglasPartido.clave(a).compareTo(ReglasPartido.clave(b)));
        return lista;
    }

    public Resultado registrar(int idPartido, String golesLocalTxt, String golesVisitanteTxt) {
        Partido p = dao.obtenerPorId(idPartido);
        if (p == null) {
            return Resultado.error("El partido ya no existe");
        }
        Integer gl = entero(golesLocalTxt);
        Integer gv = entero(golesVisitanteTxt);
        if (gl == null || gv == null) {
            return Resultado.error("Los goles deben ser números enteros");
        }

        String error = ReglasResultado.validarGoles(gl);
        if (error == null) error = ReglasResultado.validarGoles(gv);
        if (error == null) error = ReglasResultado.validarFecha(p.getFecha(), new Date());
        if (error != null) {
            return Resultado.error(error);
        }

        p.setGolesLocal(gl);
        p.setGolesVisitante(gv);
        p.setJugado(true);
        dao.actualizar(p);
        return Resultado.exito();
    }

    public void quitar(int idPartido) {
        Partido p = dao.obtenerPorId(idPartido);
        if (p != null) {
            p.setJugado(false);
            p.setGolesLocal(0);
            p.setGolesVisitante(0);
            dao.actualizar(p);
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