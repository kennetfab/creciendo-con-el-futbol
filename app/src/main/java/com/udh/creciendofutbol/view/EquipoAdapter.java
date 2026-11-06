package com.udh.creciendofutbol.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.model.Equipo;

import java.util.List;

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.EquipoViewHolder> {

    public interface OnEquipoClickListener {
        void onEquipoClick(Equipo equipo);
    }

    private final List<Equipo> equipos;
    private final OnEquipoClickListener listener;

    public EquipoAdapter(List<Equipo> equipos, OnEquipoClickListener listener) {
        this.equipos = equipos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public EquipoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_equipo, parent, false);
        return new EquipoViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull EquipoViewHolder holder, int position) {
        Equipo equipo = equipos.get(position);
        holder.tvNombreEquipo.setText(equipo.getNombre());
        holder.tvCategoriaEquipo.setText(equipo.getCategoria());
        holder.itemView.setOnClickListener(v -> listener.onEquipoClick(equipo));
    }

    @Override
    public int getItemCount() {
        return equipos.size();
    }

    static class EquipoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreEquipo, tvCategoriaEquipo;

        EquipoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreEquipo = itemView.findViewById(R.id.tvNombreEquipo);
            tvCategoriaEquipo = itemView.findViewById(R.id.tvCategoriaEquipo);
        }
    }
}