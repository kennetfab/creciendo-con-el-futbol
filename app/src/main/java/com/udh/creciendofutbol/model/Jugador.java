package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "jugador",
        foreignKeys = @ForeignKey(entity = Equipo.class,
                parentColumns = "id",
                childColumns = "equipoId",
                onDelete = ForeignKey.CASCADE),
        indices = @Index("equipoId"))
public class Jugador {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int equipoId;
    private String nombre;
    private int dorsal;
    private int edad;
    private String posicion;

    public Jugador(int equipoId, String nombre, int dorsal, int edad, String posicion) {
        this.equipoId = equipoId;
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.edad = edad;
        this.posicion = posicion;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getEquipoId() { return equipoId; }
    public String getNombre() { return nombre; }
    public int getDorsal() { return dorsal; }
    public int getEdad() { return edad; }
    public String getPosicion() { return posicion; }
}