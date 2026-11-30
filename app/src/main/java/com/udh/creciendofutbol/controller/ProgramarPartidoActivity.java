package com.udh.creciendofutbol.controller;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.service.PartidoService;
import com.udh.creciendofutbol.service.Resultado;
import com.udh.creciendofutbol.view.PartidoAdapter;

import java.util.List;

public class ProgramarPartidoActivity extends BaseActivity {

    private Spinner spLocal, spVisitante, spCancha;
    private EditText etFecha, etHora;
    private SwitchCompat swNotificar;
    private Button btnProgramar;
    private RecyclerView rv;
    private TextView tvVacio;
    private PartidoAdapter adapter;
    private PartidoService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programar_partido);

        AppDatabase db = AppDatabase.obtener(this);
        service = new PartidoService(db.partidoDao(), db.canchaDao());

        spLocal = findViewById(R.id.spLocal);
        spVisitante = findViewById(R.id.spVisitante);
        spCancha = findViewById(R.id.spCancha);
        etFecha = findViewById(R.id.etFechaPartido);
        etHora = findViewById(R.id.etHoraPartido);
        swNotificar = findViewById(R.id.swNotificar);
        btnProgramar = findViewById(R.id.btnProgramar);
        tvVacio = findViewById(R.id.tvPartidosVacio);

        cargarSpinners();

        List<Partido> lista = service.listar();
        rv = findViewById(R.id.rvPartidos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PartidoAdapter(lista, this::confirmarEliminar);
        rv.setAdapter(adapter);

        if (Build.VERSION.SDK_INT >= 33) {
            swNotificar.setOnCheckedChangeListener((b, marcado) -> {
                if (marcado && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 100);
                }
            });
        }

        btnProgramar.setOnClickListener(v -> programar());
        mostrarListaOVacio(lista);
    }

    private void cargarSpinners() {
        List<String> equipos = service.nombresEquipos();
        List<String> canchas = service.nombresCanchas();
        spLocal.setAdapter(crearAdapter(equipos));
        spVisitante.setAdapter(crearAdapter(equipos));
        spCancha.setAdapter(crearAdapter(canchas));

        if (equipos.size() < 2 || canchas.isEmpty()) {
            btnProgramar.setEnabled(false);
            Toast.makeText(this, R.string.msg_faltan_datos_partido, Toast.LENGTH_LONG).show();
        }
    }

    private ArrayAdapter<String> crearAdapter(List<String> datos) {
        ArrayAdapter<String> a = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, datos);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return a;
    }

    private String seleccionado(Spinner sp) {
        Object item = sp.getSelectedItem();
        return item == null ? "" : item.toString();
    }

    private void programar() {
        String local = seleccionado(spLocal);
        String visitante = seleccionado(spVisitante);
        String cancha = seleccionado(spCancha);
        String fecha = etFecha.getText().toString();
        String hora = etHora.getText().toString();
        boolean notificar = swNotificar.isChecked();

        Resultado r = service.registrar(local, visitante, cancha, fecha, hora, notificar);
        if (!r.esOk()) {
            Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }
        Toast.makeText(this, R.string.msg_partido_programado, Toast.LENGTH_SHORT).show();
        if (notificar) {
            Notificador.avisarPartido(this, local, visitante, fecha.trim(), hora.trim());
        }
        etFecha.setText("");
        etHora.setText("");
        swNotificar.setChecked(false);
        refrescar();
    }

    private void confirmarEliminar(Partido partido) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_partido_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_partido_mensaje,
                        partido.getLocal(), partido.getVisitante()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    service.eliminar(partido);
                    refrescar();
                    Toast.makeText(this, R.string.msg_partido_eliminado, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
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