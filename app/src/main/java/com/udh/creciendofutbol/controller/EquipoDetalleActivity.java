package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.udh.creciendofutbol.R;

public class EquipoDetalleActivity extends BaseActivity {

    public static final String EXTRA_NOMBRE = "nombre";
    public static final String EXTRA_DELEGADO = "delegado";
    public static final String EXTRA_CATEGORIA = "categoria";
    public static final String EXTRA_JUGADORES = "jugadores";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipo_detalle);

        Intent intent = getIntent();
        String nombre = intent.getStringExtra(EXTRA_NOMBRE);
        String delegado = intent.getStringExtra(EXTRA_DELEGADO);
        String categoria = intent.getStringExtra(EXTRA_CATEGORIA);
        int jugadores = intent.getIntExtra(EXTRA_JUGADORES, 0);

        ((TextView) findViewById(R.id.tvDetalleNombre)).setText(nombre);
        ((TextView) findViewById(R.id.tvDetalleCategoria))
                .setText(getString(R.string.label_categoria_valor, categoria));
        ((TextView) findViewById(R.id.tvDetalleDelegado))
                .setText(getString(R.string.label_delegado, delegado));
        ((TextView) findViewById(R.id.tvDetalleJugadores))
                .setText(getString(R.string.label_jugadores, jugadores));
    }
}