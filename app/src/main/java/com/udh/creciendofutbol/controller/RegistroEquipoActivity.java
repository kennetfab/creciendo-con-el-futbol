package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Equipo;
import com.udh.creciendofutbol.model.EquipoDao;

public class RegistroEquipoActivity extends BaseActivity {

    private EditText etNombreEquipo, etNombreDelegado;
    private Spinner spCategoria;
    private CheckBox chkReglamento;
    private EquipoDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_equipo);

        dao = AppDatabase.obtener(this).equipoDao();

        etNombreEquipo = findViewById(R.id.etNombreEquipo);
        etNombreDelegado = findViewById(R.id.etNombreDelegado);
        spCategoria = findViewById(R.id.spCategoria);
        chkReglamento = findViewById(R.id.chkReglamento);
        Button btnGuardar = findViewById(R.id.btnGuardarEquipo);

        btnGuardar.setOnClickListener(v -> validarYGuardar());
    }

    private void validarYGuardar() {
        String nombre = etNombreEquipo.getText().toString().trim();
        String delegado = etNombreDelegado.getText().toString().trim();

        if (nombre.isEmpty()) {
            etNombreEquipo.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (delegado.isEmpty()) {
            etNombreDelegado.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (!chkReglamento.isChecked()) {
            Toast.makeText(this, R.string.error_reglamento, Toast.LENGTH_SHORT).show();
            return;
        }

        Equipo equipo = new Equipo(nombre, delegado,
                spCategoria.getSelectedItem().toString(), 0);
        dao.insertar(equipo);

        Toast.makeText(this, R.string.msg_equipo_guardado, Toast.LENGTH_SHORT).show();
        etNombreEquipo.setText("");
        etNombreDelegado.setText("");
        chkReglamento.setChecked(false);
    }
}