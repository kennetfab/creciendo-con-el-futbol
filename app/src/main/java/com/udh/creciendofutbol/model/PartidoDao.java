package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PartidoDao {

    @Insert
    long insertar(Partido partido);

    @Update
    int actualizar(Partido partido);

    @Delete
    void eliminar(Partido partido);

    @Query("SELECT * FROM partido")
    List<Partido> obtenerTodos();

    @Query("SELECT * FROM partido WHERE id = :id")
    Partido obtenerPorId(int id);

    @Query("SELECT nombre FROM equipo ORDER BY nombre")
    List<String> obtenerNombresEquipos();
}