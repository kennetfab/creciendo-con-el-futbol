package com.udh.creciendofutbol.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Campeonato;

import java.util.List;

public class CampeonatoAdapter
        extends RecyclerView.Adapter<CampeonatoAdapter.CampeonatoViewHolder> {

    public interface OnCampeonatoLongClickListener {
        void onCampeonatoLongClick(Campeonato campeonato);
    }

    private List<Campeonato> campeonatos;
    private final OnCampeonatoLongClickListener listener;

    public CampeonatoAdapter(List<Campeonato> campeonatos,
                             OnCampeonatoLongClickListener listener) {
        this.campeonatos = campeonatos;
        this.listener = listener;
    }

    public void actualizar(List<Campeonato> nuevos) {
        this.campeonatos = nuevos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CampeonatoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_campeonato, parent, false);
        return new CampeonatoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull CampeonatoViewHolder holder, int position) {
        Campeonato c = campeonatos.get(position);
        holder.tvNombre.setText(c.getNombre());
        holder.tvDetalle.setText(holder.itemView.getContext().getString(
                R.string.campeonato_detalle,
                c.getCategoria(), c.getFormato(), c.getFechaInicio()));
        holder.itemView.setOnLongClickListener(v -> {
            listener.onCampeonatoLongClick(c);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return campeonatos.size();
    }

    static class CampeonatoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDetalle;

        CampeonatoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCampeonato);
            tvDetalle = itemView.findViewById(R.id.tvDetalleCampeonato);
        }
    }
}