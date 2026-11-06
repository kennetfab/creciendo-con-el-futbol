package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import com.udh.creciendofutbol.R;

public class ProgramarPartidoActivity extends BaseActivity {

    private Spinner spLocal, spVisitante;
    private EditText etFecha, etHora;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programar_partido);

        spLocal = findViewById(R.id.spLocal);
        spVisitante = findViewById(R.id.spVisitante);
        etFecha = findViewById(R.id.etFecha);
        etHora = findViewById(R.id.etHora);
        Button btnProgramar = findViewById(R.id.btnProgramar);

        btnProgramar.setOnClickListener(v -> validarYProgramar());
    }

    private void validarYProgramar() {
        if (etFecha.getText().toString().trim().isEmpty()) {
            etFecha.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (etHora.getText().toString().trim().isEmpty()) {
            etHora.setError(getString(R.string.error_campo_vacio));
            return;
        }
        if (spLocal.getSelectedItemPosition() == spVisitante.getSelectedItemPosition()) {
            Toast.makeText(this, R.string.msg_mismo_equipo, Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, R.string.msg_partido_programado, Toast.LENGTH_SHORT).show();
        etFecha.setText("");
        etHora.setText("");
    }
}