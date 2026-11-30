package com.udh.creciendofutbol.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.AppDatabase;
import com.udh.creciendofutbol.model.Evento;
import com.udh.creciendofutbol.model.Jugador;
import com.udh.creciendofutbol.model.Partido;
import com.udh.creciendofutbol.service.EventoService;
import com.udh.creciendofutbol.service.Resultado;

import java.util.ArrayList;
import java.util.List;

public class EventosActivity extends BaseActivity {

    private static final String[] TIPOS = {Evento.GOL, Evento.AMARILLA, Evento.ROJA};

    private Spinner spPartido, spJugador, spTipo;
    private EditText etMinuto;
    private Button btnGuardar;
    private ListView lv;
    private TextView tvVacio;
    private ArrayAdapter<String> adapterLista;
    private EventoService service;

    private List<Partido> partidos = new ArrayList<>();
    private List<Jugador> jugadores = new ArrayList<>();
    private List<Evento> eventos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_eventos);

        AppDatabase db = AppDatabase.obtener(this);
        service = new EventoService(db.eventoDao(), db.partidoDao());

        spPartido = findViewById(R.id.spPartidoEvento);
        spJugador = findViewById(R.id.spJugadorEvento);
        spTipo = findViewById(R.id.spTipoEvento);
        etMinuto = findViewById(R.id.etMinuto);
        btnGuardar = findViewById(R.id.btnGuardarEvento);
        tvVacio = findViewById(R.id.tvEventosVacio);
        lv = findViewById(R.id.lvEventos);

        adapterLista = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, new ArrayList<>());
        lv.setAdapter(adapterLista);
        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            confirmarEliminar(eventos.get(position));
            return true;
        });

        partidos = service.partidosJugados();
        if (partidos.isEmpty()) {
            btnGuardar.setEnabled(false);
            tvVacio.setText(R.string.msg_sin_partidos_jugados);
            tvVacio.setVisibility(View.VISIBLE);
            return;
        }

        List<String> descripciones = new ArrayList<>();
        for (Partido p : partidos) {
            descripciones.add(getString(R.string.partido_resumen,
                    p.getLocal(), p.getVisitante(), p.getFecha(), p.getHora()));
        }
        spPartido.setAdapter(crearAdapter(descripciones));
        spPartido.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                cargarPartido(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
        btnGuardar.setOnClickListener(v -> guardar());
    }

    private ArrayAdapter<String> crearAdapter(List<String> datos) {
        ArrayAdapter<String> a = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, datos);
        a.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return a;
    }

    private void cargarPartido(int posicion) {
        Partido p = partidos.get(posicion);
        jugadores = service.jugadoresDelPartido(p);
        List<String> nombres = new ArrayList<>();
        for (Jugador j : jugadores) {
            nombres.add(getString(R.string.jugador_linea1, j.getDorsal(), j.getNombre()));
        }
        spJugador.setAdapter(crearAdapter(nombres));
        refrescarEventos();
    }

    private void refrescarEventos() {
        int pos = spPartido.getSelectedItemPosition();
        if (pos < 0) {
            return;
        }
        eventos = service.listar(partidos.get(pos).getId());
        List<String> lineas = new ArrayList<>();
        for (Evento e : eventos) {
            lineas.add(getString(R.string.evento_linea, e.getMinuto(),
                    textoTipo(e.getTipo()), service.nombreJugador(e.getJugadorId())));
        }
        adapterLista.clear();
        adapterLista.addAll(lineas);
        adapterLista.notifyDataSetChanged();
        if (lineas.isEmpty()) {
            tvVacio.setText(R.string.msg_sin_eventos);
            tvVacio.setVisibility(View.VISIBLE);
        } else {
            tvVacio.setVisibility(View.GONE);
        }
    }

    private String textoTipo(String tipo) {
        if (Evento.GOL.equals(tipo)) return getString(R.string.evento_gol);
        if (Evento.AMARILLA.equals(tipo)) return getString(R.string.evento_amarilla);
        return getString(R.string.evento_roja);
    }

    private void guardar() {
        int posPartido = spPartido.getSelectedItemPosition();
        int posJugador = spJugador.getSelectedItemPosition();
        if (posPartido < 0 || posJugador < 0) {
            Toast.makeText(this, R.string.error_campo_vacio, Toast.LENGTH_LONG).show();
            return;
        }
        Resultado r = service.registrar(
                partidos.get(posPartido).getId(),
                jugadores.get(posJugador).getId(),
                TIPOS[spTipo.getSelectedItemPosition()],
                etMinuto.getText().toString());
        if (!r.esOk()) {
            Toast.makeText(this, r.getMensaje(), Toast.LENGTH_LONG).show();
            return;
        }
        Toast.makeText(this, R.string.msg_evento_guardado, Toast.LENGTH_SHORT).show();
        etMinuto.setText("");
        refrescarEventos();
    }

    private void confirmarEliminar(Evento evento) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.dialogo_eliminar_evento_titulo)
                .setMessage(getString(R.string.dialogo_eliminar_evento_mensaje,
                        service.nombreJugador(evento.getJugadorId())))
                .setPositiveButton(R.string.btn_eliminar, (d, w) -> {
                    service.eliminar(evento);
                    refrescarEventos();
                    Toast.makeText(this, R.string.msg_evento_eliminado, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancelar, null)
                .show();
    }
}