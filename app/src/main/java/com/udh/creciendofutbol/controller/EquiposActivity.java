package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.EquipoData;
import com.udh.creciendofutbol.view.EquipoAdapter;

import java.util.List;

public class EquiposActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);

        RecyclerView rvEquipos = findViewById(R.id.rvEquipos);
        rvEquipos.setLayoutManager(new LinearLayoutManager(this));

        List<Equipo> equipos = EquipoData.obtenerEquipos();
        EquipoAdapter adapter = new EquipoAdapter(equipos, this::abrirDetalle);
        rvEquipos.setAdapter(adapter);
    }

    private void abrirDetalle(Equipo equipo) {
        Intent intent = new Intent(this, EquipoDetalleActivity.class);
        intent.putExtra(EquipoDetalleActivity.EXTRA_NOMBRE, equipo.getNombre());
        intent.putExtra(EquipoDetalleActivity.EXTRA_DELEGADO, equipo.getDelegado());
        intent.putExtra(EquipoDetalleActivity.EXTRA_CATEGORIA, equipo.getCategoria());
        intent.putExtra(EquipoDetalleActivity.EXTRA_JUGADORES, equipo.getJugadores());
        startActivity(intent);
    }
}