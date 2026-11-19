package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Cancha;
import com.udh.creciendofutbol.model.CanchaDao;

import java.util.ArrayList;
import java.util.List;

public class CanchaService {

    private final CanchaDao dao;

    public CanchaService(CanchaDao dao) {
        this.dao = dao;
    }

    public List<Cancha> listar() {
        return dao.obtenerTodas();
    }

    public Resultado registrar(String nombre, String direccion, String tipo, String capacidadTxt) {
        Integer capacidad = entero(capacidadTxt);
        if (capacidad == null) {
            return Resultado.error("La capacidad debe ser un número");
        }

        String error = ReglasCancha.validarNombre(nombre, dao.obtenerNombres());
        if (error == null) error = ReglasCancha.validarDireccion(direccion);
        if (error == null) error = ReglasCancha.validarCapacidad(capacidad);
        if (error != null) {
            return Resultado.error(error);
        }

        dao.insertar(new Cancha(nombre.trim(), direccion.trim(), tipo, capacidad));
        return Resultado.exito();
    }

    public Resultado actualizar(int id, String nombre, String direccion, String tipo, String capacidadTxt) {
        Cancha actual = dao.obtenerPorId(id);
        if (actual == null) {
            return Resultado.error("La cancha ya no existe");
        }
        Integer capacidad = entero(capacidadTxt);
        if (capacidad == null) {
            return Resultado.error("La capacidad debe ser un número");
        }

        // Su propio nombre no cuenta como repetido
        List<String> usados = new ArrayList<>(dao.obtenerNombres());
        usados.remove(actual.getNombre());

        String error = ReglasCancha.validarNombre(nombre, usados);
        if (error == null) error = ReglasCancha.validarDireccion(direccion);
        if (error == null) error = ReglasCancha.validarCapacidad(capacidad);
        if (error != null) {
            return Resultado.error(error);
        }

        Cancha nueva = new Cancha(nombre.trim(), direccion.trim(), tipo, capacidad);
        nueva.setId(id);
        dao.actualizar(nueva);
        return Resultado.exito();
    }

    public void eliminar(Cancha cancha) {
        dao.eliminar(cancha);
    }

    private Integer entero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            return null;
        }
    }
}