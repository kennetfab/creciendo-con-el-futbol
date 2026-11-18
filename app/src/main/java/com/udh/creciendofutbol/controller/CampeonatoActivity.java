package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Campeonato;
import com.udh.creciendofutbol.service.CampeonatoService;
import com.udh.creciendofutbol.service.Resultado;
import com.udh.creciendofutbol.view.CampeonatoAdapter;

import java.util.List;

public class CampeonatoActivity extends BaseActivity {

    private EditText etNombre, etFecha;
    private Spinner spCategoria, spFormato;
    private Button btnGuardar, btnCancelar;
    private RecyclerView rv;
    private TextView tvVacio;
    private CampeonatoAdapter adapter;
    private CampeonatoService service;

    // null = modo registrar; con valor = modo editar ese campeonato
    private Integer idEnEdicion = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campeonato);

        service = new CampeonatoService(AppDatabase.obtener(this).campeonatoDao());

        etNombre = findViewById(R.id.etNombreCampeonato);
        etFecha = findViewById(R.id.etFechaInicio);
        spCategoria = findViewById(R.id.spCategoriaCampeonato);
        spFormato = findViewById(R.id.spFormatoCampeonato);
        btnGuardar = findViewById(R.id.btnGuardarCampeonato);
        btnCancelar = findViewById(R.id.btnCancelarEdicionCampeonato);
        tvVacio = findViewById(R.id.tvCampeonatosVacio);

        rv = findViewById(R.id.rvCampeonatos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CampeonatoAdapter(service.listar(), this::mostrarOpciones);
        rv.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> guardar());
        btnCancelar.setOnClickListener(v -> salirDeEdicion());

        mostrarListaOVacio(service.listar());
    }

    private void guardar() {
        String nombre = etNombre.getText().toString().trim();
        String fecha = etFecha.getText().toString().trim();
        String categoria = spCategoria.getSelectedItem().toString();
        String formato = spFormato.getSelectedItem().toString();

        boolean editando = idEnEdicion != null;
        Resultado r = editando
                ? service.actualizar(idEnEdicion, nombre, categoria, formato, fecha)
                : service.registrar(nombre, categoria, formato, fecha);

        if (!r.esOk()) {
            Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }

        Toast.makeText(this,
                editando ? R.string.msg_campeonato_actualizado : R.string.msg_campeonato_guardado,
                Toast.LENGTH_SHORT).show();
        salirDeEdicion();
        refrescar();
    }

    private void mostrarOpciones(Campeonato campeonato) {
        String[] opciones = {getString(R.string.btn_editar), getString(R.string.btn_eliminar)};
        new AlertDialog.Builder(this)
                .setTitle(campeonato.getNombre())
                .setItems(opciones, (d, which) -> {
                    if (which == 0) {
                        iniciarEdicion(campeonato);
                    } else {
                        confirmarEliminar(campeonato);
                    }
                })
                .show();
    }

    private void iniciarEdicion(Campeonato c) {
        idEnEdicion = c.getId();
        etNombre.setText(c.getNombre());
        etFecha.setText(c.getFechaInicio());
        seleccionar(spCategoria, c.getCategoria());
        seleccionar(spFormato, c.getFormato());
        btnGuardar.setText(R.string.btn_actualizar_campeonato);
        btnCancelar.setVisibility(View.VISIBLE);
    }

    private void salirDeEdicion() {
        idEnEdicion = null;
        etNombre.setText("");
        etFecha.setText("");
        etNombre.setError(null);
        btnGuardar.setText(R.string.btn_guardar_campeonato);
        btnCancelar.setVisibility(View.GONE);
    }

    private void confirmarEliminar(Campeonato campeonato) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_mensaje, campeonato.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    service.eliminar(campeonato);
                    if (idEnEdicion != null && idEnEdicion == campeonato.getId()) {
                        salirDeEdicion();
                    }
                    refrescar();
                    Toast.makeText(this, R.string.msg_campeonato_eliminado,
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }

    private void refrescar() {
        List<Campeonato> lista = service.listar();
        adapter.actualizar(lista);
        mostrarListaOVacio(lista);
    }

    private void mostrarListaOVacio(List<Campeonato> lista) {
        boolean vacia = lista.isEmpty();
        tvVacio.setVisibility(vacia ? View.VISIBLE : View.GONE);
        rv.setVisibility(vacia ? View.GONE : View.VISIBLE);
    }

    private void seleccionar(Spinner spinner, String valor) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equals(valor)) {
                spinner.setSelection(i);
                return;
            }
        }
    }
}