package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CanchaDao {

    @Insert
    long insertar(Cancha cancha);

    @Update
    int actualizar(Cancha cancha);

    @Delete
    void eliminar(Cancha cancha);

    @Query("SELECT * FROM cancha ORDER BY nombre")
    List<Cancha> obtenerTodas();

    @Query("SELECT * FROM cancha WHERE id = :id")
    Cancha obtenerPorId(int id);

    @Query("SELECT nombre FROM cancha")
    List<String> obtenerNombres();
}