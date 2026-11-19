package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.CanchaDao;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.model.PartidoDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class PartidoService {

    private final PartidoDao dao;
    private final CanchaDao canchaDao;

    public PartidoService(PartidoDao dao, CanchaDao canchaDao) {
        this.dao = dao;
        this.canchaDao = canchaDao;
    }

    /** Partidos ordenados por fecha y hora. */
    public List<Partido> listar() {
        List<Partido> lista = new ArrayList<>(dao.obtenerTodos());
        Collections.sort(lista, (a, b) ->
                ReglasPartido.clave(a).compareTo(ReglasPartido.clave(b)));
        return lista;
    }

    public List<String> nombresEquipos() {
        return dao.obtenerNombresEquipos();
    }

    public List<String> nombresCanchas() {
        List<String> nombres = new ArrayList<>(canchaDao.obtenerNombres());
        Collections.sort(nombres);
        return nombres;
    }

    public Resultado registrar(String local, String visitante, String cancha,
                               String fecha, String hora, boolean notificar) {
        String error = ReglasPartido.validarEquipos(local, visitante);
        if (error == null) error = ReglasPartido.validarCancha(cancha);
        if (error == null) error = ReglasPartido.validarFecha(fecha, new Date());
        if (error == null) error = ReglasPartido.validarHora(hora);
        if (error == null) {
            error = ReglasPartido.validarDisponibilidad(
                    local, visitante, cancha, fecha, hora, dao.obtenerTodos());
        }
        if (error != null) {
            return Resultado.error(error);
        }

        dao.insertar(new Partido(local.trim(), visitante.trim(), cancha.trim(),
                fecha.trim(), hora.trim(), notificar));
        return Resultado.exito();
    }

    public void eliminar(Partido partido) {
        dao.eliminar(partido);
    }
}