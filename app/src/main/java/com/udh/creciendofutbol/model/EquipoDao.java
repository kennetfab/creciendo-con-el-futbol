package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface EquipoDao {

    @Insert
    long insertar(Equipo equipo);

    @Query("SELECT * FROM equipo ORDER BY nombre")
    List<Equipo> obtenerTodos();

    @Query("SELECT COUNT(*) FROM equipo")
    int contar();
}