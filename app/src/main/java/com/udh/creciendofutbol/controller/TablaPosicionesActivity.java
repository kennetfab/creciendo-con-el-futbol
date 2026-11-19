package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.service.FilaPosicion;
import com.udh.creciendofutbol.service.TablaService;
import com.udh.creciendofutbol.view.PosicionAdapter;

import java.util.ArrayList;
import java.util.List;

public class TablaPosicionesActivity extends BaseActivity {

    private RecyclerView rv;
    private TextView tvVacia;
    private PosicionAdapter adapter;
    private TablaService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabla_posiciones);

        service = new TablaService(AppDatabase.obtener(this).partidoDao());
        tvVacia = findViewById(R.id.tvTablaVacia);
        rv = findViewById(R.id.rvTabla);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PosicionAdapter(new ArrayList<>());
        rv.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<FilaPosicion> tabla = service.posiciones();
        adapter.actualizar(tabla);
        boolean vacia = tabla.isEmpty();
        tvVacia.setVisibility(vacia ? View.VISIBLE : View.GONE);
        rv.setVisibility(vacia ? View.GONE : View.VISIBLE);
    }
}