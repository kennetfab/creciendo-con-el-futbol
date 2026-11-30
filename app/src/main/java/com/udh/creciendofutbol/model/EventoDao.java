package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EventoDao {

    @Insert
    long insertar(Evento evento);

    @Delete
    void eliminar(Evento evento);

    @Query("SELECT * FROM evento WHERE partidoId = :partidoId ORDER BY minuto")
    List<Evento> obtenerPorPartido(int partidoId);

    @Query("SELECT * FROM evento WHERE jugadorId = :jugadorId")
    List<Evento> obtenerPorJugador(int jugadorId);

    @Query("SELECT * FROM jugador WHERE equipoId = :equipoId ORDER BY dorsal")
    List<Jugador> jugadoresDeEquipo(int equipoId);

    @Query("SELECT * FROM jugador WHERE id = :id")
    Jugador jugadorPorId(int id);

    @Query("SELECT * FROM jugador")
    List<Jugador> todosLosJugadores();

    @Query("SELECT id FROM equipo WHERE nombre = :nombre LIMIT 1")
    Integer idEquipoPorNombre(String nombre);

    @Query("SELECT * FROM equipo")
    List<Equipo> todosLosEquipos();
}