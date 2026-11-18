package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CampeonatoDao {

    @Insert
    long insertar(Campeonato campeonato);

    @Update
    int actualizar(Campeonato campeonato);

    @Delete
    void eliminar(Campeonato campeonato);

    @Query("SELECT * FROM campeonato ORDER BY id DESC")
    List<Campeonato> obtenerTodos();

    @Query("SELECT * FROM campeonato WHERE id = :id")
    Campeonato obtenerPorId(int id);

    @Query("SELECT nombre FROM campeonato")
    List<String> obtenerNombres();

    @Query("SELECT COUNT(*) FROM campeonato")
    int contar();
}