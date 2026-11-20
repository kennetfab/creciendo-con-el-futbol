package com.udh.creciendofutbol.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Partido;

import java.util.List;

public class ResultadoAdapter extends RecyclerView.Adapter<ResultadoAdapter.VH> {

    public interface OnPartidoLongClick {
        void alMantener(Partido partido);
    }

    private List<Partido> lista;
    private final OnPartidoLongClick listener;

    public ResultadoAdapter(List<Partido> lista, OnPartidoLongClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void actualizar(List<Partido> nueva) {
        this.lista = nueva;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_partido, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Partido p = lista.get(position);
        Context c = h.itemView.getContext();
        if (p.isJugado()) {
            h.linea1.setText(c.getString(R.string.resultado_linea1,
                    p.getLocal(), p.getGolesLocal(), p.getGolesVisitante(), p.getVisitante()));
        } else {
            h.linea1.setText(c.getString(R.string.partido_linea1, p.getLocal(), p.getVisitante()));
        }
        h.linea2.setText(c.getString(R.string.partido_linea2, p.getFecha(), p.getHora()));
        h.linea3.setText(p.isJugado() ? R.string.estado_finalizado : R.string.estado_pendiente);
        h.itemView.setOnLongClickListener(v -> {
            listener.alMantener(p);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView linea1, linea2, linea3;

        VH(@NonNull View itemView) {
            super(itemView);
            linea1 = itemView.findViewById(R.id.tvPartidoLinea1);
            linea2 = itemView.findViewById(R.id.tvPartidoLinea2);
            linea3 = itemView.findViewById(R.id.tvPartidoLinea3);
        }
    }
}