package com.udh.creciendofutbol.service;

import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.EquipoDao;
import com.udh.creciendofutbol.model.Jugador;
import com.udh.creciendofutbol.model.JugadorDao;

import java.util.ArrayList;
import java.util.List;

public class JugadorService {

    private final JugadorDao jugadorDao;
    private final EquipoDao equipoDao;

    public JugadorService(JugadorDao jugadorDao, EquipoDao equipoDao) {
        this.jugadorDao = jugadorDao;
        this.equipoDao = equipoDao;
    }

    public List<Jugador> listar(int equipoId) {
        return jugadorDao.obtenerPorEquipo(equipoId);
    }

    public Resultado registrar(int equipoId, String nombre, String dorsalTxt,
                               String edadTxt, String posicion) {
        Equipo equipo = equipoDao.obtenerPorId(equipoId);
        if (equipo == null) {
            return Resultado.error("El equipo ya no existe");
        }
        Integer dorsal = entero(dorsalTxt);
        Integer edad = entero(edadTxt);
        if (dorsal == null) {
            return Resultado.error("El dorsal debe ser un número");
        }
        if (edad == null) {
            return Resultado.error("La edad debe ser un número");
        }

        String error = ReglasJugador.validarCupo(jugadorDao.contarPorEquipo(equipoId));
        if (error == null) error = ReglasJugador.validarNombre(nombre);
        if (error == null) error = ReglasJugador.validarDorsal(dorsal, jugadorDao.obtenerDorsales(equipoId));
        if (error == null) error = ReglasJugador.validarEdad(edad, equipo.getCategoria());
        if (error != null) {
            return Resultado.error(error);
        }

        jugadorDao.insertar(new Jugador(equipoId, nombre.trim(), dorsal, edad, posicion));
        sincronizar(equipoId);
        return Resultado.exito();
    }

    public Resultado actualizar(int id, String nombre, String dorsalTxt,
                                String edadTxt, String posicion) {
        Jugador actual = jugadorDao.obtenerPorId(id);
        if (actual == null) {
            return Resultado.error("El jugador ya no existe");
        }
        Equipo equipo = equipoDao.obtenerPorId(actual.getEquipoId());
        if (equipo == null) {
            return Resultado.error("El equipo ya no existe");
        }
        Integer dorsal = entero(dorsalTxt);
        Integer edad = entero(edadTxt);
        if (dorsal == null) {
            return Resultado.error("El dorsal debe ser un número");
        }
        if (edad == null) {
            return Resultado.error("La edad debe ser un número");
        }

        // Su propio dorsal no cuenta como repetido
        List<Integer> usados = new ArrayList<>(jugadorDao.obtenerDorsales(actual.getEquipoId()));
        usados.remove(Integer.valueOf(actual.getDorsal()));

        String error = ReglasJugador.validarNombre(nombre);
        if (error == null) error = ReglasJugador.validarDorsal(dorsal, usados);
        if (error == null) error = ReglasJugador.validarEdad(edad, equipo.getCategoria());
        if (error != null) {
            return Resultado.error(error);
        }

        Jugador nuevo = new Jugador(actual.getEquipoId(), nombre.trim(), dorsal, edad, posicion);
        nuevo.setId(id);
        jugadorDao.actualizar(nuevo);
        return Resultado.exito();
    }

    public void eliminar(Jugador jugador) {
        jugadorDao.eliminar(jugador);
        sincronizar(jugador.getEquipoId());
    }

    private void sincronizar(int equipoId) {
        equipoDao.actualizarJugadores(equipoId, jugadorDao.contarPorEquipo(equipoId));
    }

    private Integer entero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            return null;
        }
    }
}