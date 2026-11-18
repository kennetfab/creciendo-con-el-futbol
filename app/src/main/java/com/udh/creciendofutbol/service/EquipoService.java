package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.EquipoDao;

import java.util.List;

public class EquipoService {

    private final EquipoDao dao;

    public EquipoService(EquipoDao dao) {
        this.dao = dao;
    }

    public List<Equipo> listar() {
        return dao.obtenerTodos();
    }

    public Equipo buscar(int id) {
        return dao.obtenerPorId(id);
    }

    public Resultado registrar(String nombre, String delegado, String categoria) {
        String error = ReglasEquipo.validarNombre(nombre, dao.obtenerNombres());
        if (error == null) {
            error = ReglasEquipo.validarDelegado(delegado);
        }
        if (error != null) {
            return Resultado.error(error);
        }
        dao.insertar(new Equipo(nombre.trim(), delegado.trim(), categoria, 0));
        return Resultado.exito();
    }

    public Resultado actualizar(int id, String nombre, String delegado, String categoria) {
        Equipo actual = dao.obtenerPorId(id);
        if (actual == null) {
            return Resultado.error("El equipo ya no existe");
        }
        List<String> nombres = dao.obtenerNombres();
        nombres.remove(actual.getNombre());

        String error = ReglasEquipo.validarNombre(nombre, nombres);
        if (error == null) {
            error = ReglasEquipo.validarDelegado(delegado);
        }
        if (error != null) {
            return Resultado.error(error);
        }
        Equipo nuevo = new Equipo(nombre.trim(), delegado.trim(), categoria,
                actual.getJugadores());
        nuevo.setId(id);
        dao.actualizar(nuevo);
        return Resultado.exito();
    }

    public Resultado eliminar(int id) {
        Equipo actual = dao.obtenerPorId(id);
        if (actual == null) {
            return Resultado.error("El equipo ya no existe");
        }
        dao.eliminar(actual);
        return Resultado.exito();
    }
}