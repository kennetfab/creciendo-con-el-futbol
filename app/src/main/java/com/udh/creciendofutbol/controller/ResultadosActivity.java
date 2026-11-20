package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.service.Resultado;
import com.udh.creciendofutbol.service.ResultadoService;
import com.udh.creciendofutbol.view.ResultadoAdapter;

import java.util.List;

public class ResultadosActivity extends BaseActivity {

    private RecyclerView rv;
    private TextView tvVacio;
    private ResultadoAdapter adapter;
    private ResultadoService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);

        service = new ResultadoService(AppDatabase.obtener(this).partidoDao());
        tvVacio = findViewById(R.id.tvResultadosVacio);

        List<Partido> lista = service.listar();
        rv = findViewById(R.id.rvResultados);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ResultadoAdapter(lista, this::mostrarDialogo);
        rv.setAdapter(adapter);
        mostrarListaOVacio(lista);
    }

    private void mostrarDialogo(Partido partido) {
        View vista = getLayoutInflater().inflate(R.layout.dialog_resultado, null);
        TextView tvLocal = vista.findViewById(R.id.tvDlgLocal);
        TextView tvVisitante = vista.findViewById(R.id.tvDlgVisitante);
        EditText etLocal = vista.findViewById(R.id.etDlgGolesLocal);
        EditText etVisitante = vista.findViewById(R.id.etDlgGolesVisitante);

        tvLocal.setText(getString(R.string.label_goles_de, partido.getLocal()));
        tvVisitante.setText(getString(R.string.label_goles_de, partido.getVisitante()));
        if (partido.isJugado()) {
            etLocal.setText(String.valueOf(partido.getGolesLocal()));
            etVisitante.setText(String.valueOf(partido.getGolesVisitante()));
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(R.string.titulo_dialogo_resultado)
                .setView(vista)
                .setPositiveButton(R.string.btn_guardar_resultado, null)
                .setNegativeButton(R.string.btn_cancelar, null);

        if (partido.isJugado()) {
            builder.setNeutralButton(R.string.btn_quitar_resultado, (d, w) -> {
                service.quitar(partido.getId());
                refrescar();
                Toast.makeText(this, R.string.msg_resultado_quitado, Toast.LENGTH_SHORT).show();
            });
        }

        AlertDialog dialogo = builder.show();
        // Se sobrescribe el botón para que el diálogo no se cierre si hay un error
        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            Resultado r = service.registrar(partido.getId(),
                    etLocal.getText().toString(), etVisitante.getText().toString());
            if (!r.esOk()) {
                Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
                return;
            }
            dialogo.dismiss();
            refrescar();
            Toast.makeText(this, R.string.msg_resultado_guardado, Toast.LENGTH_SHORT).show();
        });
    }

    private void refrescar() {
        List<Partido> lista = service.listar();
        adapter.actualizar(lista);
        mostrarListaOVacio(lista);
    }

    private void mostrarListaOVacio(List<Partido> lista) {
        boolean vacia = lista.isEmpty();
        tvVacio.setVisibility(vacia ? View.VISIBLE : View.GONE);
        rv.setVisibility(vacia ? View.GONE : View.VISIBLE);
    }
}