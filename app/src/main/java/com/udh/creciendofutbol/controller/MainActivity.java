package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.udh.creciendofutbol.R;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnVerEquipos = findViewById(R.id.btnVerEquipos);
        Button btnRegistrarEquipo = findViewById(R.id.btnRegistrarEquipo);
        Button btnProgramarPartido = findViewById(R.id.btnProgramarPartido);
        Button btnCampeonatos = findViewById(R.id.btnCampeonatos);
        Button btnCanchas = findViewById(R.id.btnCanchas);
        Button btnResultados = findViewById(R.id.btnResultados);
        Button btnTabla = findViewById(R.id.btnTabla);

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
    }
}