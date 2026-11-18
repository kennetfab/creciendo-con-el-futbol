package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.service.EquipoService;
import com.udh.creciendofutbol.view.EquipoAdapter;

import java.util.List;

public class EquiposActivity extends BaseActivity {

    private RecyclerView rvEquipos;
    private TextView tvVacio;
    private EquipoService servicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);

        servicio = new EquipoService(AppDatabase.obtener(this).equipoDao());

        rvEquipos = findViewById(R.id.rvEquipos);
        tvVacio = findViewById(R.id.tvEquiposVacio);
        rvEquipos.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<Equipo> lista = servicio.listar();
        tvVacio.setVisibility(lista.isEmpty() ? View.VISIBLE : View.GONE);
        rvEquipos.setAdapter(new EquipoAdapter(lista, this::abrirDetalle));
    }

    private void abrirDetalle(Equipo equipo) {
        Intent intent = new Intent(this, EquipoDetalleActivity.class);
        intent.putExtra(EquipoDetalleActivity.EXTRA_ID, equipo.getId());
        startActivity(intent);
    }
}