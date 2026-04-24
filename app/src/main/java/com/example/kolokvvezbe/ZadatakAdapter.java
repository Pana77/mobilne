package com.example.kolokvvezbe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kolokvvezbe.R;
import com.example.kolokvvezbe.Zadatak;

import java.util.List;

public class ZadatakAdapter extends RecyclerView.Adapter<ZadatakAdapter.ViewHolder> {

    private List<Zadatak> lista;

    public ZadatakAdapter(List<Zadatak> lista) {
        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNaziv, tvVreme;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNaziv = itemView.findViewById(R.id.tv_naziv);
            tvVreme = itemView.findViewById(R.id.tv_vreme);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_zadatak, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Zadatak z = lista.get(position);
        holder.tvNaziv.setText(z.getNaziv());
        holder.tvVreme.setText(z.getVreme());
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}