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
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.Jugador;
import com.udh.creciendofutbol.service.JugadorService;
import com.udh.creciendofutbol.service.Resultado;
import com.udh.creciendofutbol.view.JugadorAdapter;

import java.util.List;

public class JugadoresActivity extends BaseActivity {

    public static final String EXTRA_EQUIPO_ID = "equipo_id";

    private EditText etNombre, etDorsal, etEdad;
    private Spinner spPosicion;
    private Button btnGuardar, btnCancelar;
    private RecyclerView rv;
    private TextView tvVacio;
    private JugadorAdapter adapter;
    private JugadorService service;
    private int equipoId;
    private Integer idEnEdicion = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jugadores);

        equipoId = getIntent().getIntExtra(EXTRA_EQUIPO_ID, -1);
        AppDatabase db = AppDatabase.obtener(this);
        Equipo equipo = db.equipoDao().obtenerPorId(equipoId);
        if (equipo == null) {
            finish();
            return;
        }
        service = new JugadorService(db.jugadorDao(), db.equipoDao());

        ((TextView) findViewById(R.id.tvTituloJugadores))
                .setText(getString(R.string.titulo_jugadores_de, equipo.getNombre()));
        etNombre = findViewById(R.id.etNombreJugador);
        etDorsal = findViewById(R.id.etDorsal);
        etEdad = findViewById(R.id.etEdad);
        spPosicion = findViewById(R.id.spPosicion);
        btnGuardar = findViewById(R.id.btnGuardarJugador);
        btnCancelar = findViewById(R.id.btnCancelarEdicionJugador);
        tvVacio = findViewById(R.id.tvJugadoresVacio);

        rv = findViewById(R.id.rvJugadores);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new JugadorAdapter(service.listar(equipoId), this::mostrarOpciones);
        rv.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> guardar());
        btnCancelar.setOnClickListener(v -> salirDeEdicion());
        mostrarListaOVacio(service.listar(equipoId));
    }

    private void guardar() {
        String nombre = etNombre.getText().toString();
        String dorsal = etDorsal.getText().toString();
        String edad = etEdad.getText().toString();
        String posicion = spPosicion.getSelectedItem().toString();

        boolean editando = idEnEdicion != null;
        Resultado r = editando
                ? service.actualizar(idEnEdicion, nombre, dorsal, edad, posicion)
                : service.registrar(equipoId, nombre, dorsal, edad, posicion);

        if (!r.esOk()) {
            Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }
        Toast.makeText(this,
                editando ? R.string.msg_jugador_actualizado : R.string.msg_jugador_guardado,
                Toast.LENGTH_SHORT).show();
        salirDeEdicion();
        refrescar();
    }

    private void mostrarOpciones(Jugador jugador) {
        String[] opciones = {getString(R.string.btn_editar), getString(R.string.btn_eliminar)};
        new AlertDialog.Builder(this)
                .setTitle(jugador.getNombre())
                .setItems(opciones, (d, which) -> {
                    if (which == 0) {
                        iniciarEdicion(jugador);
                    } else {
                        confirmarEliminar(jugador);
                    }
                })
                .show();
    }

    private void iniciarEdicion(Jugador j) {
        idEnEdicion = j.getId();
        etNombre.setText(j.getNombre());
        etDorsal.setText(String.valueOf(j.getDorsal()));
        etEdad.setText(String.valueOf(j.getEdad()));
        for (int i = 0; i < spPosicion.getCount(); i++) {
            if (spPosicion.getItemAtPosition(i).toString().equals(j.getPosicion())) {
                spPosicion.setSelection(i);
                break;
            }
        }
        btnGuardar.setText(R.string.btn_actualizar_jugador);
        btnCancelar.setVisibility(View.VISIBLE);
    }

    private void salirDeEdicion() {
        idEnEdicion = null;
        etNombre.setText("");
        etDorsal.setText("");
        etEdad.setText("");
        btnGuardar.setText(R.string.btn_guardar_jugador);
        btnCancelar.setVisibility(View.GONE);
    }

    private void confirmarEliminar(Jugador jugador) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_jugador_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_jugador_mensaje, jugador.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    service.eliminar(jugador);
                    if (idEnEdicion != null && idEnEdicion == jugador.getId()) {
                        salirDeEdicion();
                    }
                    refrescar();
                    Toast.makeText(this, R.string.msg_jugador_eliminado, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }

    private void refrescar() {
        List<Jugador> lista = service.listar(equipoId);
        adapter.actualizar(lista);
        mostrarListaOVacio(lista);
    }

    private void mostrarListaOVacio(List<Jugador> lista) {
        boolean vacia = lista.isEmpty();
        tvVacio.setVisibility(vacia ? View.VISIBLE : View.GONE);
        rv.setVisibility(vacia ? View.GONE : View.VISIBLE);
    }
}