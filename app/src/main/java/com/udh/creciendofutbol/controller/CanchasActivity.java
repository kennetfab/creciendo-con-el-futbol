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
import com.udh.creciendofutbol.model.Cancha;
import com.udh.creciendofutbol.service.CanchaService;
import com.udh.creciendofutbol.service.Resultado;
import com.udh.creciendofutbol.view.CanchaAdapter;

import java.util.List;

public class CanchasActivity extends BaseActivity {

    private EditText etNombre, etDireccion, etCapacidad;
    private Spinner spTipo;
    private Button btnGuardar, btnCancelar;
    private RecyclerView rv;
    private TextView tvVacio;
    private CanchaAdapter adapter;
    private CanchaService service;
    private Integer idEnEdicion = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_canchas);

        service = new CanchaService(AppDatabase.obtener(this).canchaDao());

        etNombre = findViewById(R.id.etNombreCancha);
        etDireccion = findViewById(R.id.etDireccionCancha);
        etCapacidad = findViewById(R.id.etCapacidad);
        spTipo = findViewById(R.id.spTipoCancha);
        btnGuardar = findViewById(R.id.btnGuardarCancha);
        btnCancelar = findViewById(R.id.btnCancelarEdicionCancha);
        tvVacio = findViewById(R.id.tvCanchasVacio);

        List<Cancha> lista = service.listar();
        rv = findViewById(R.id.rvCanchas);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CanchaAdapter(lista, this::mostrarOpciones);
        rv.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> guardar());
        btnCancelar.setOnClickListener(v -> salirDeEdicion());
        mostrarListaOVacio(lista);
    }

    private void guardar() {
        String nombre = etNombre.getText().toString();
        String direccion = etDireccion.getText().toString();
        String capacidad = etCapacidad.getText().toString();
        String tipo = spTipo.getSelectedItem().toString();

        boolean editando = idEnEdicion != null;
        Resultado r = editando
                ? service.actualizar(idEnEdicion, nombre, direccion, tipo, capacidad)
                : service.registrar(nombre, direccion, tipo, capacidad);

        if (!r.esOk()) {
            Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }
        Toast.makeText(this,
                editando ? R.string.msg_cancha_actualizada : R.string.msg_cancha_guardada,
                Toast.LENGTH_SHORT).show();
        salirDeEdicion();
        refrescar();
    }

    private void mostrarOpciones(Cancha cancha) {
        String[] opciones = {getString(R.string.btn_editar), getString(R.string.btn_eliminar)};
        new AlertDialog.Builder(this)
                .setTitle(cancha.getNombre())
                .setItems(opciones, (d, which) -> {
                    if (which == 0) {
                        iniciarEdicion(cancha);
                    } else {
                        confirmarEliminar(cancha);
                    }
                })
                .show();
    }

    private void iniciarEdicion(Cancha c) {
        idEnEdicion = c.getId();
        etNombre.setText(c.getNombre());
        etDireccion.setText(c.getDireccion());
        etCapacidad.setText(String.valueOf(c.getCapacidad()));
        for (int i = 0; i < spTipo.getCount(); i++) {
            if (spTipo.getItemAtPosition(i).toString().equals(c.getTipo())) {
                spTipo.setSelection(i);
                break;
            }
        }
        btnGuardar.setText(R.string.btn_actualizar_cancha);
        btnCancelar.setVisibility(View.VISIBLE);
    }

    private void salirDeEdicion() {
        idEnEdicion = null;
        etNombre.setText("");
        etDireccion.setText("");
        etCapacidad.setText("");
        btnGuardar.setText(R.string.btn_guardar_cancha);
        btnCancelar.setVisibility(View.GONE);
    }

    private void confirmarEliminar(Cancha cancha) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_cancha_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_cancha_mensaje, cancha.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    service.eliminar(cancha);
                    if (idEnEdicion != null && idEnEdicion == cancha.getId()) {
                        salirDeEdicion();
                    }
                    refrescar();
                    Toast.makeText(this, R.string.msg_cancha_eliminada, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }

    private void refrescar() {
        List<Cancha> lista = service.listar();
        adapter.actualizar(lista);
        mostrarListaOVacio(lista);
    }

    private void mostrarListaOVacio(List<Cancha> lista) {
        boolean vacia = lista.isEmpty();
        tvVacio.setVisibility(vacia ? View.VISIBLE : View.GONE);
        rv.setVisibility(vacia ? View.GONE : View.VISIBLE);
    }
}