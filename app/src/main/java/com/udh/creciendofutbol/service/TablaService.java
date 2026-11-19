package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.PartidoDao;

import java.util.List;

public class TablaService {

    private final PartidoDao dao;

    public TablaService(PartidoDao dao) {
        this.dao = dao;
    }

    public List<FilaPosicion> posiciones() {
        return ReglasTabla.calcular(dao.obtenerNombresEquipos(), dao.obtenerTodos());
    }
}