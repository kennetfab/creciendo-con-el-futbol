package com.udh.creciendofutbol.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UsuarioDao {

    @Insert
    long insertar(Usuario usuario);

    @Query("SELECT * FROM usuario WHERE usuario = :usuario COLLATE NOCASE LIMIT 1")
    Usuario buscar(String usuario);

    @Query("SELECT COUNT(*) FROM usuario")
    int contar();
}