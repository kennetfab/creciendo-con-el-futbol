package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.service.EstadisticaService;
import com.udh.creciendofutbol.service.FilaEstadistica;

import java.util.ArrayList;
import java.util.List;

public class SancionesActivity extends BaseActivity {

    private ArrayAdapter<String> adapter;
    private TextView tvVacia;
    private EstadisticaService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_simple);

        AppDatabase db = AppDatabase.obtener(this);
        service = new EstadisticaService(db.eventoDao(), db.partidoDao());

        ((TextView) findViewById(R.id.tvTituloLista)).setText(R.string.titulo_sanciones);
        TextView ayuda = findViewById(R.id.tvAyudaLista);
        ayuda.setText(R.string.ayuda_sanciones);
        ayuda.setVisibility(View.VISIBLE);
        tvVacia = findViewById(R.id.tvListaVacia);
        tvVacia.setText(R.string.msg_sin_sanciones);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        ((ListView) findViewById(R.id.lvLista)).setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        List<String> lineas = new ArrayList<>();
        for (FilaEstadistica f : service.sancionados()) {
            lineas.add(getString(R.string.sancion_linea, f.getNombre(), f.getEquipo()));
        }
        adapter.clear();
        adapter.addAll(lineas);
        adapter.notifyDataSetChanged();
        tvVacia.setVisibility(lineas.isEmpty() ? View.VISIBLE : View.GONE);
    }
}