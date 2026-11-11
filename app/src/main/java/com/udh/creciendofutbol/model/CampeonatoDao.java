package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CampeonatoDao {

    @Insert
    long insertar(Campeonato campeonato);

    @Query("SELECT * FROM campeonato ORDER BY id DESC")
    List<Campeonato> obtenerTodos();

    @Delete
    void eliminar(Campeonato campeonato);
}