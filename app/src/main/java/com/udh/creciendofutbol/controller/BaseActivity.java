package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.udh.creciendofutbol.R;

public class BaseActivity extends AppCompatActivity {

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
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
        } else if (id == R.id.menu_tabla) {
            startActivity(new Intent(this, TablaPosicionesActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}