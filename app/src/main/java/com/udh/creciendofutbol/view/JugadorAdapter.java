package com.udh.creciendofutbol.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Jugador;

import java.util.List;

public class JugadorAdapter extends RecyclerView.Adapter<JugadorAdapter.VH> {

    public interface OnJugadorLongClick {
        void alMantener(Jugador jugador);
    }

    private List<Jugador> lista;
    private final OnJugadorLongClick listener;

    public JugadorAdapter(List<Jugador> lista, OnJugadorLongClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void actualizar(List<Jugador> nueva) {
        this.lista = nueva;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_jugador, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Jugador j = lista.get(position);
        h.linea1.setText(h.itemView.getContext()
                .getString(R.string.jugador_linea1, j.getDorsal(), j.getNombre()));
        h.linea2.setText(h.itemView.getContext()
                .getString(R.string.jugador_linea2, j.getPosicion(), j.getEdad()));
        h.itemView.setOnLongClickListener(v -> {
            listener.alMantener(j);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView linea1, linea2;

        VH(@NonNull View itemView) {
            super(itemView);
            linea1 = itemView.findViewById(R.id.tvJugadorLinea1);
            linea2 = itemView.findViewById(R.id.tvJugadorLinea2);
        }
    }
}