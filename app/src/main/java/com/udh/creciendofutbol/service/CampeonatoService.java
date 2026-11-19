package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Campeonato;
import com.udh.creciendofutbol.model.CampeonatoDao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CampeonatoService {

    private final CampeonatoDao dao;

    public CampeonatoService(CampeonatoDao dao) {
        this.dao = dao;
    }

    public List<Campeonato> listar() {
        return dao.obtenerTodos();
    }

    public Campeonato buscar(int id) {
        return dao.obtenerPorId(id);
    }

    public Resultado registrar(String nombre, String categoria, String formato, String fecha) {
        String error = ReglasCampeonato.validarNombre(nombre, dao.obtenerNombres());
        if (error == null) {
            error = ReglasCampeonato.validarFecha(fecha, LocalDate.now());
        }
        if (error != null) {
            return Resultado.error(error);
        }
        dao.insertar(new Campeonato(nombre.trim(), categoria, formato, fecha.trim()));
        return Resultado.exito();
    }

    public Resultado actualizar(int id, String nombre, String categoria, String formato,
                                String fecha) {
        Campeonato actual = dao.obtenerPorId(id);
        if (actual == null) {
            return Resultado.error("El campeonato ya no existe");
        }

        // Al editar, su propio nombre no cuenta como repetido
        List<String> otros = new ArrayList<>(dao.obtenerNombres());
        Iterator<String> it = otros.iterator();
        while (it.hasNext()) {
            if (it.next().equalsIgnoreCase(actual.getNombre())) {
                it.remove();
                break;
            }
        }

        String error = ReglasCampeonato.validarNombre(nombre, otros);
        if (error == null) {
            error = ReglasCampeonato.validarFecha(fecha, LocalDate.now());
        }
        if (error != null) {
            return Resultado.error(error);
        }

        Campeonato nuevo = new Campeonato(nombre.trim(), categoria, formato, fecha.trim());
        nuevo.setId(id);
        dao.actualizar(nuevo);
        return Resultado.exito();
    }

    public void eliminar(Campeonato campeonato) {
        dao.eliminar(campeonato);
    }
}