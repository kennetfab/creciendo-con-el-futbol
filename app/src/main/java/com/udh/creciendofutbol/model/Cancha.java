package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "cancha")
public class Cancha {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nombre;
    private String direccion;
    private String tipo;
    private int capacidad;

    public Cancha(String nombre, String direccion, String tipo, int capacidad) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.tipo = tipo;
        this.capacidad = capacidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public String getDireccion() { return direccion; }
    public String getTipo() { return tipo; }
    public int getCapacidad() { return capacidad; }
}