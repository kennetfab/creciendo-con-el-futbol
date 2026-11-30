package com.udh.creciendofutbol.model;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Campeonato.class, Equipo.class, Jugador.class, Cancha.class,
        Partido.class, Usuario.class, Evento.class}, version = 7, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instancia;

    public abstract CampeonatoDao campeonatoDao();

    public abstract EquipoDao equipoDao();

    public abstract JugadorDao jugadorDao();

    public abstract CanchaDao canchaDao();

    public abstract PartidoDao partidoDao();

    public abstract UsuarioDao usuarioDao();

    public abstract EventoDao eventoDao();

    public static synchronized AppDatabase obtener(Context contexto) {
        if (instancia == null) {
            instancia = Room.databaseBuilder(
                            contexto.getApplicationContext(),
                            AppDatabase.class,
                            "creciendo_futbol.db")
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instancia;
    }
}