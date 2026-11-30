package com.udh.creciendofutbol.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuario")
public class Usuario {

    public static final String ADMIN = "ADMIN";
    public static final String DELEGADO = "DELEGADO";

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String usuario;
    private String claveHash;
    private String rol;

    public Usuario(String usuario, String claveHash, String rol) {
        this.usuario = usuario;
        this.claveHash = claveHash;
        this.rol = rol;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public String getClaveHash() { return claveHash; }
    public String getRol() { return rol; }
}