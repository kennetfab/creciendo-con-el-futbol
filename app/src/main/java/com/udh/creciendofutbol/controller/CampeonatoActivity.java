package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Campeonato;
import com.udh.creciendofutbol.model.CampeonatoDao;
import com.udh.creciendofutbol.view.CampeonatoAdapter;

public class CampeonatoActivity extends BaseActivity {

    private EditText etNombre, etFecha;
    private Spinner spCategoria, spFormato;
    private CampeonatoAdapter adapter;
    private CampeonatoDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_campeonato);

        dao = AppDatabase.obtener(this).campeonatoDao();

        etNombre = findViewById(R.id.etNombreCampeonato);
        etFecha = findViewById(R.id.etFechaInicio);
        spCategoria = findViewById(R.id.spCategoriaCampeonato);
        spFormato = findViewById(R.id.spFormatoCampeonato);
        Button btnGuardar = findViewById(R.id.btnGuardarCampeonato);

        RecyclerView rv = findViewById(R.id.rvCampeonatos);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CampeonatoAdapter(dao.obtenerTodos(), this::confirmarEliminar);
        rv.setAdapter(adapter);

        btnGuardar.setOnClickListener(v -> validarYGuardar());
    }

    private void validarYGuardar() {
        String nombre = etNombre.getText().toString().trim();
        String fecha = etFecha.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (fecha.isEmpty()) {
            etFecha.setError(getString(R.string.error_campo_vacio));
            return;
        }

        Campeonato campeonato = new Campeonato(
                nombre,
                spCategoria.getSelectedItem().toString(),
                spFormato.getSelectedItem().toString(),
                fecha);
        dao.insertar(campeonato);

        adapter.actualizar(dao.obtenerTodos());
        etNombre.setText("");
        etFecha.setText("");
        Toast.makeText(this, R.string.msg_campeonato_guardado, Toast.LENGTH_SHORT).show();
    }

    private void confirmarEliminar(Campeonato campeonato) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_mensaje, campeonato.getNombre()))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    dao.eliminar(campeonato);
                    adapter.actualizar(dao.obtenerTodos());
                    Toast.makeText(this, R.string.msg_campeonato_eliminado,
                            Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}