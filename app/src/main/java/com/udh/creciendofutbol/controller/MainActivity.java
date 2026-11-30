package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.service.Sesion;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ((TextView) findViewById(R.id.tvUsuario)).setText(
                getString(R.string.msg_bienvenida, Sesion.nombre(), Sesion.rol()));

        Button btnVerEquipos = findViewById(R.id.btnVerEquipos);
        Button btnRegistrarEquipo = findViewById(R.id.btnRegistrarEquipo);
        Button btnProgramarPartido = findViewById(R.id.btnProgramarPartido);
        Button btnCampeonatos = findViewById(R.id.btnCampeonatos);
        Button btnCanchas = findViewById(R.id.btnCanchas);
        Button btnResultados = findViewById(R.id.btnResultados);
        Button btnTabla = findViewById(R.id.btnTabla);
        Button btnEventos = findViewById(R.id.btnEventos);
        Button btnEstadisticas = findViewById(R.id.btnEstadisticas);
        Button btnSanciones = findViewById(R.id.btnSanciones);
        Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        btnVerEquipos.setOnClickListener(v ->
                startActivity(new Intent(this, EquiposActivity.class)));
        btnRegistrarEquipo.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroEquipoActivity.class)));
        btnProgramarPartido.setOnClickListener(v ->
                startActivity(new Intent(this, ProgramarPartidoActivity.class)));
        btnCampeonatos.setOnClickListener(v ->
                startActivity(new Intent(this, CampeonatoActivity.class)));
        btnCanchas.setOnClickListener(v ->
                startActivity(new Intent(this, CanchasActivity.class)));
        btnResultados.setOnClickListener(v ->
                startActivity(new Intent(this, ResultadosActivity.class)));
        btnTabla.setOnClickListener(v ->
                startActivity(new Intent(this, TablaPosicionesActivity.class)));
        btnEventos.setOnClickListener(v ->
                startActivity(new Intent(this, EventosActivity.class)));
        btnEstadisticas.setOnClickListener(v ->
                startActivity(new Intent(this, EstadisticasActivity.class)));
        btnSanciones.setOnClickListener(v ->
                startActivity(new Intent(this, SancionesActivity.class)));
        btnCerrarSesion.setOnClickListener(v -> {
            Sesion.cerrar();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        if (!Sesion.esAdmin()) {
            btnProgramarPartido.setVisibility(View.GONE);
            btnCampeonatos.setVisibility(View.GONE);
            btnCanchas.setVisibility(View.GONE);
            btnResultados.setVisibility(View.GONE);
            btnEventos.setVisibility(View.GONE);
        }
    }
}