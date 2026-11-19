package com.udh.creciendofutbol.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Cancha;

import java.util.List;

public class CanchaAdapter extends RecyclerView.Adapter<CanchaAdapter.VH> {

    public interface OnCanchaLongClick {
        void alMantener(Cancha cancha);
    }

    private List<Cancha> lista;
    private final OnCanchaLongClick listener;

    public CanchaAdapter(List<Cancha> lista, OnCanchaLongClick listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void actualizar(List<Cancha> nueva) {
        this.lista = nueva;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_cancha, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Cancha c = lista.get(position);
        h.linea1.setText(c.getNombre());
        h.linea2.setText(h.itemView.getContext()
                .getString(R.string.cancha_linea2, c.getTipo(), c.getCapacidad()));
        h.linea3.setText(c.getDireccion());
        h.itemView.setOnLongClickListener(v -> {
            listener.alMantener(c);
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
            linea1 = itemView.findViewById(R.id.tvCanchaLinea1);
            linea2 = itemView.findViewById(R.id.tvCanchaLinea2);
            linea3 = itemView.findViewById(R.id.tvCanchaLinea3);
        }
    }
}