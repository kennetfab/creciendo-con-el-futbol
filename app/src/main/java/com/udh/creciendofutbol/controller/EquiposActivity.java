package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.EquipoData;
import com.udh.creciendofutbol.model.EquipoDao;
import com.udh.creciendofutbol.view.EquipoAdapter;

public class EquiposActivity extends BaseActivity {

    private RecyclerView rvEquipos;
    private EquipoDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);

        dao = AppDatabase.obtener(this).equipoDao();

        rvEquipos = findViewById(R.id.rvEquipos);
        rvEquipos.setLayoutManager(new LinearLayoutManager(this));

        if (dao.contar() == 0) {
            for (Equipo e : EquipoData.obtenerEquipos()) {
                dao.insertar(e);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        rvEquipos.setAdapter(new EquipoAdapter(dao.obtenerTodos(), this::abrirDetalle));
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