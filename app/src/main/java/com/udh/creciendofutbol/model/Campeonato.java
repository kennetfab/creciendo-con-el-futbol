package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "campeonato")
public class Campeonato {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nombre;
    private String categoria;
    private String formato;
    private String fechaInicio;

    public Campeonato(String nombre, String categoria, String formato, String fechaInicio) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.formato = formato;
        this.fechaInicio = fechaInicio;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getFormato() { return formato; }
    public String getFechaInicio() { return fechaInicio; }
}