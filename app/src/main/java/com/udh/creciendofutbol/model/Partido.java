package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "partido")
public class Partido {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String local;
    private String visitante;
    private String cancha;
    private String fecha;   // dd/MM/yyyy
    private String hora;    // HH:mm
    private boolean notificar;
    private boolean jugado;
    private int golesLocal;
    private int golesVisitante;

    public Partido(String local, String visitante, String cancha,
                   String fecha, String hora, boolean notificar) {
        this.local = local;
        this.visitante = visitante;
        this.cancha = cancha;
        this.fecha = fecha;
        this.hora = hora;
        this.notificar = notificar;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getLocal() { return local; }
    public String getVisitante() { return visitante; }
    public String getCancha() { return cancha; }
    public String getFecha() { return fecha; }
    public String getHora() { return hora; }
    public boolean isNotificar() { return notificar; }
    public boolean isJugado() { return jugado; }
    public void setJugado(boolean jugado) { this.jugado = jugado; }
    public int getGolesLocal() { return golesLocal; }
    public void setGolesLocal(int golesLocal) { this.golesLocal = golesLocal; }
    public int getGolesVisitante() { return golesVisitante; }
    public void setGolesVisitante(int golesVisitante) { this.golesVisitante = golesVisitante; }
}