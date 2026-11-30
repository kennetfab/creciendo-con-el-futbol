package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.service.Sesion;

import java.util.Arrays;
import java.util.List;

public class BaseActivity extends AppCompatActivity {

    /** Pantallas que el rol delegado no puede abrir. */
    private static final List<Class<?>> SOLO_ADMIN = Arrays.asList(
            CampeonatoActivity.class, CanchasActivity.class, ProgramarPartidoActivity.class,
            ResultadosActivity.class, EventosActivity.class);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!Sesion.activa()) {
            irALogin();
            return;
        }
        if (SOLO_ADMIN.contains(getClass()) && !Sesion.esAdmin()) {
            Toast.makeText(this, R.string.msg_sin_permiso, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        boolean admin = Sesion.esAdmin();
        menu.findItem(R.id.menu_programar_partido).setVisible(admin);
        menu.findItem(R.id.menu_campeonatos).setVisible(admin);
        menu.findItem(R.id.menu_canchas).setVisible(admin);
        menu.findItem(R.id.menu_resultados).setVisible(admin);
        menu.findItem(R.id.menu_eventos).setVisible(admin);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_inicio) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            return true;
        } else if (id == R.id.menu_equipos) {
            startActivity(new Intent(this, EquiposActivity.class));
            return true;
        } else if (id == R.id.menu_registrar_equipo) {
            startActivity(new Intent(this, RegistroEquipoActivity.class));
            return true;
        } else if (id == R.id.menu_programar_partido) {
            startActivity(new Intent(this, ProgramarPartidoActivity.class));
            return true;
        } else if (id == R.id.menu_campeonatos) {
            startActivity(new Intent(this, CampeonatoActivity.class));
            return true;
        } else if (id == R.id.menu_canchas) {
            startActivity(new Intent(this, CanchasActivity.class));
            return true;
        } else if (id == R.id.menu_resultados) {
            startActivity(new Intent(this, ResultadosActivity.class));
            return true;
        } else if (id == R.id.menu_eventos) {
            startActivity(new Intent(this, EventosActivity.class));
            return true;
        } else if (id == R.id.menu_tabla) {
            startActivity(new Intent(this, TablaPosicionesActivity.class));
            return true;
        } else if (id == R.id.menu_estadisticas) {
            startActivity(new Intent(this, EstadisticasActivity.class));
            return true;
        } else if (id == R.id.menu_sanciones) {
            startActivity(new Intent(this, SancionesActivity.class));
            return true;
        } else if (id == R.id.menu_cerrar_sesion) {
            Sesion.cerrar();
            irALogin();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void irALogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}