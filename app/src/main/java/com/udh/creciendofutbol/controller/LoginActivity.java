package com.udh.creciendofutbol.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Usuario;
import com.udh.creciendofutbol.service.AuthService;
import com.udh.creciendofutbol.service.ReglasAcceso;
import com.udh.creciendofutbol.service.Sesion;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsuario, etClave;
    private AuthService service;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        service = new AuthService(AppDatabase.obtener(this).usuarioDao());
        service.sembrarSiVacio();

        etUsuario = findViewById(R.id.etUsuario);
        etClave = findViewById(R.id.etClave);
        Button btnIngresar = findViewById(R.id.btnIngresar);
        Button btnConsulta = findViewById(R.id.btnConsultaPublica);

        btnIngresar.setOnClickListener(v -> ingresar());
        btnConsulta.setOnClickListener(v ->
                startActivity(new Intent(this, ConsultaPublicaActivity.class)));
    }

    private void ingresar() {
        String usuario = etUsuario.getText().toString();
        String clave = etClave.getText().toString();

        String error = ReglasAcceso.validarCredenciales(usuario, clave);
        if (error != null) {
            Toast.makeText(this, error, Toast.LENGTH_LONG).show();
            return;
        }
        Usuario u = service.autenticar(usuario, clave);
        if (u == null) {
            Toast.makeText(this, R.string.msg_credenciales_invalidas, Toast.LENGTH_LONG).show();
            return;
        }
        Sesion.iniciar(u);
        etClave.setText("");
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}