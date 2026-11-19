package com.udh.creciendofutbol.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.creciendofutbol.R;
import com.udh.creciendofutbol.service.FilaPosicion;

import java.util.List;

public class PosicionAdapter extends RecyclerView.Adapter<PosicionAdapter.VH> {

    private List<FilaPosicion> lista;

    public PosicionAdapter(List<FilaPosicion> lista) {
        this.lista = lista;
    }

    public void actualizar(List<FilaPosicion> nueva) {
        this.lista = nueva;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_posicion, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        FilaPosicion f = lista.get(position);
        h.nombre.setText((position + 1) + ". " + f.getNombre());
        h.pj.setText(String.valueOf(f.getPj()));
        h.pg.setText(String.valueOf(f.getPg()));
        h.pe.setText(String.valueOf(f.getPe()));
        h.pp.setText(String.valueOf(f.getPp()));
        h.gf.setText(String.valueOf(f.getGf()));
        h.gc.setText(String.valueOf(f.getGc()));
        h.dg.setText(String.valueOf(f.getDg()));
        h.pts.setText(String.valueOf(f.getPuntos()));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView nombre, pj, pg, pe, pp, gf, gc, dg, pts;

        VH(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.tvPosNombre);
            pj = itemView.findViewById(R.id.tvPosPj);
            pg = itemView.findViewById(R.id.tvPosPg);
            pe = itemView.findViewById(R.id.tvPosPe);
            pp = itemView.findViewById(R.id.tvPosPp);
            gf = itemView.findViewById(R.id.tvPosGf);
            gc = itemView.findViewById(R.id.tvPosGc);
            dg = itemView.findViewById(R.id.tvPosDg);
            pts = itemView.findViewById(R.id.tvPosPts);
        }
    }
}