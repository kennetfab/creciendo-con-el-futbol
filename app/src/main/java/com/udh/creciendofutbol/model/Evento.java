package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "evento")
public class Evento {

    public static final String GOL = "GOL";
    public static final String AMARILLA = "AMARILLA";
    public static final String ROJA = "ROJA";

    @PrimaryKey(autoGenerate = true)
    private int id;
    private int partidoId;
    private int jugadorId;
    private String tipo;
    private int minuto;

    public Evento(int partidoId, int jugadorId, String tipo, int minuto) {
        this.partidoId = partidoId;
        this.jugadorId = jugadorId;
        this.tipo = tipo;
        this.minuto = minuto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getPartidoId() { return partidoId; }
    public int getJugadorId() { return jugadorId; }
    public String getTipo() { return tipo; }
    public int getMinuto() { return minuto; }
}