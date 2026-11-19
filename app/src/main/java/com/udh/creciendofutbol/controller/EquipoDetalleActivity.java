package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.service.EquipoService;
import com.udh.creciendofutbol.service.Resultado;

public class EquipoDetalleActivity extends BaseActivity {

    public static final String EXTRA_ID = "id";

    private EquipoService servicio;
    private int idEquipo;
    private Equipo equipo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_detalle);

        servicio = new EquipoService(AppDatabase.obtener(this).equipoDao());
        idEquipo = getIntent().getIntExtra(EXTRA_ID, -1);

        Button btnEditar = findViewById(R.id.btnEditarEquipo);
        Button btnEliminar = findViewById(R.id.btnEliminarEquipo);

        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(this, RegistroEquipoActivity.class);
            intent.putExtra(RegistroEquipoActivity.EXTRA_ID, idEquipo);
            startActivity(intent);
        });
        btnEliminar.setOnClickListener(v -> confirmarEliminar());
        findViewById(R.id.btnVerJugadores).setOnClickListener(v -> {
            android.content.Intent i =
                    new android.content.Intent(this, JugadoresActivity.class);
            i.putExtra(JugadoresActivity.EXTRA_EQUIPO_ID,
                    getIntent().getIntExtra(EXTRA_ID, -1));
            startActivity(i);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        equipo = servicio.buscar(idEquipo);
        if (equipo == null) {
            finish();
            return;
        }
        ((TextView) findViewById(R.id.tvDetalleNombre)).setText(equipo.getNombre());
        ((TextView) findViewById(R.id.tvDetalleCategoria))
                .setText(getString(R.string.label_categoria_valor, equipo.getCategoria()));
        ((TextView) findViewById(R.id.tvDetalleDelegado))
                .setText(getString(R.string.label_delegado, equipo.getDelegado()));
        ((TextView) findViewById(R.id.tvDetalleJugadores))
                .setText(getString(R.string.label_jugadores, equipo.getJugadores()));
    }

    private void confirmarEliminar() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_equipo_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_equipo_mensaje,
                        equipo.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    Resultado r = servicio.eliminar(idEquipo);
                    if (r.esOk()) {
                        Toast.makeText(this, R.string.msg_equipo_eliminado,
                                Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}