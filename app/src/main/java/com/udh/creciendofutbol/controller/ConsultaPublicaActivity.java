package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.service.FilaPosicion;
import com.udh.creciendofutbol.service.ResultadoService;
import com.udh.creciendofutbol.service.TablaService;

import java.util.ArrayList;
import java.util.List;

public class ConsultaPublicaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_simple);

        ((TextView) findViewById(R.id.tvTituloLista)).setText(R.string.titulo_consulta_publica);
        TextView tvVacia = findViewById(R.id.tvListaVacia);
        ListView lv = findViewById(R.id.lvLista);

        AppDatabase db = AppDatabase.obtener(this);
        List<FilaPosicion> tabla = new TablaService(db.partidoDao()).posiciones();
        List<Partido> partidos = new ResultadoService(db.partidoDao()).listar();

        List<String> lineas = new ArrayList<>();
        lineas.add(getString(R.string.cabecera_tabla));
        int puesto = 1;
        for (FilaPosicion f : tabla) {
            lineas.add(getString(R.string.fila_publica_tabla, puesto++, f.getNombre(),
                    f.getPuntos(), f.getPj(), f.getDg()));
        }
        lineas.add(getString(R.string.cabecera_partidos));
        for (Partido p : partidos) {
            String encabezado = p.isJugado()
                    ? getString(R.string.resultado_linea1, p.getLocal(), p.getGolesLocal(),
                    p.getGolesVisitante(), p.getVisitante())
                    : getString(R.string.partido_linea1, p.getLocal(), p.getVisitante());
            lineas.add(encabezado + "\n" + getString(R.string.partido_linea2, p.getFecha(), p.getHora()));
        }

        if (tabla.isEmpty() && partidos.isEmpty()) {
            tvVacia.setText(R.string.msg_sin_datos_publicos);
            tvVacia.setVisibility(View.VISIBLE);
        }
        lv.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lineas));
    }
}