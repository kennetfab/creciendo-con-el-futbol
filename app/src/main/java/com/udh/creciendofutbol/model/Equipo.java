package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "equipo")
public class Equipo {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private final String nombre;
    private final String delegado;
    private final String categoria;
    private final int jugadores;

    public Equipo(String nombre, String delegado, String categoria, int jugadores) {
        this.nombre = nombre;
        this.delegado = delegado;
        this.categoria = categoria;
        this.jugadores = jugadores;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public String getDelegado() { return delegado; }
    public String getCategoria() { return categoria; }
    public int getJugadores() { return jugadores; }
}