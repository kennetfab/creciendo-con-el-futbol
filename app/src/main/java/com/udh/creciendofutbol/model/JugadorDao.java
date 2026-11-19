package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface JugadorDao {

    @Insert
    long insertar(Jugador jugador);

    @Update
    int actualizar(Jugador jugador);

    @Delete
    void eliminar(Jugador jugador);

    @Query("SELECT * FROM jugador WHERE equipoId = :equipoId ORDER BY dorsal")
    List<Jugador> obtenerPorEquipo(int equipoId);

    @Query("SELECT * FROM jugador WHERE id = :id")
    Jugador obtenerPorId(int id);

    @Query("SELECT dorsal FROM jugador WHERE equipoId = :equipoId")
    List<Integer> obtenerDorsales(int equipoId);

    @Query("SELECT COUNT(*) FROM jugador WHERE equipoId = :equipoId")
    int contarPorEquipo(int equipoId);
}