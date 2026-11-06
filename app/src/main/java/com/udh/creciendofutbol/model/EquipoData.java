package com.udh.creciendofutbol.model;

import java.util.ArrayList;
import java.util.List;

public class EquipoData {
    public static List<Equipo> obtenerEquipos() {
        List<Equipo> lista = new ArrayList<>();
        lista.add(new Equipo("E.F.F Bernabeu", "Carlos Rojas", "Sub-15", 18));
        lista.add(new Equipo("Pavito Tarazona", "Luis Mendoza", "Sub-12", 16));
        lista.add(new Equipo("Juventud Pillco", "Marco Salazar", "Sub-10", 15));
        lista.add(new Equipo("Nilfrens Sports", "Jorge Vargas", "Sub-15", 20));
        lista.add(new Equipo("Amigos de balan", "Pedro Cárdenas", "Sub-15", 14));
        return lista;
    }
}