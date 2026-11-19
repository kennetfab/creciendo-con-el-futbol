package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EquipoDao {

    @Insert
    long insertar(Equipo equipo);

    @Update
    int actualizar(Equipo equipo);

    @Delete
    int eliminar(Equipo equipo);

    @Query("SELECT * FROM equipo ORDER BY nombre")
    List<Equipo> obtenerTodos();

    @Query("SELECT * FROM equipo WHERE id = :id")
    Equipo obtenerPorId(int id);

    @Query("SELECT nombre FROM equipo")
    List<String> obtenerNombres();

    @Query("SELECT COUNT(*) FROM equipo")
    int contar();

    @Query("UPDATE equipo SET jugadores = :cantidad WHERE id = :id")
    void actualizarJugadores(int id, int cantidad);
}