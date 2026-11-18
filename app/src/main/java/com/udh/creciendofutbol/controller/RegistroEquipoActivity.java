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
import com.udh.creciendofutbol.service.EquipoService;
import com.udh.creciendofutbol.service.Resultado;

public class RegistroEquipoActivity extends BaseActivity {

    public static final String EXTRA_ID = "id";

    private EditText etNombreEquipo, etNombreDelegado;
    private Spinner spCategoria;
    private CheckBox chkReglamento;
    private Button btnGuardar;
    private EquipoService servicio;
    private int idEquipo = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_equipo);

        servicio = new EquipoService(AppDatabase.obtener(this).equipoDao());

        etNombreEquipo = findViewById(R.id.etNombreEquipo);
        etNombreDelegado = findViewById(R.id.etNombreDelegado);
        spCategoria = findViewById(R.id.spCategoria);
        chkReglamento = findViewById(R.id.chkReglamento);
        btnGuardar = findViewById(R.id.btnGuardarEquipo);

        idEquipo = getIntent().getIntExtra(EXTRA_ID, -1);
        if (idEquipo != -1) {
            cargarParaEditar();
        }

        btnGuardar.setOnClickListener(v -> guardar());
    }

    private void cargarParaEditar() {
        Equipo equipo = servicio.buscar(idEquipo);
        if (equipo == null) {
            finish();
            return;
        }
        setTitle(R.string.titulo_editar_equipo);
        etNombreEquipo.setText(equipo.getNombre());
        etNombreDelegado.setText(equipo.getDelegado());
        chkReglamento.setChecked(true);
        btnGuardar.setText(R.string.btn_actualizar_equipo);

        String[] categorias = getResources().getStringArray(R.array.categorias);
        for (int i = 0; i < categorias.length; i++) {
            if (categorias[i].equals(equipo.getCategoria())) {
                spCategoria.setSelection(i);
                break;
            }
        }
    }

    private void guardar() {
        if (!chkReglamento.isChecked()) {
            Toast.makeText(this, R.string.error_reglamento, Toast.LENGTH_SHORT).show();
            return;
        }

        String nombre = etNombreEquipo.getText().toString();
        String delegado = etNombreDelegado.getText().toString();
        String categoria = spCategoria.getSelectedItem().toString();

        Resultado resultado = (idEquipo == -1)
                ? servicio.registrar(nombre, delegado, categoria)
                : servicio.actualizar(idEquipo, nombre, delegado, categoria);

        if (!resultado.esOk()) {
            Toast.makeText(this, resultado.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }

        if (idEquipo == -1) {
            Toast.makeText(this, R.string.msg_equipo_guardado, Toast.LENGTH_SHORT).show();
            etNombreEquipo.setText("");
            etNombreDelegado.setText("");
            chkReglamento.setChecked(false);
        } else {
            Toast.makeText(this, R.string.msg_equipo_actualizado, Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}