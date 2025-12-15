package com.example.appalumnoscursossamuel.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appalumnoscursossamuel.R;
import com.example.appalumnoscursossamuel.entities.Clase;
import java.util.ArrayList;
import java.util.List;

public class ClaseAdapter extends RecyclerView.Adapter<ClaseAdapter.ClaseViewHolder> {

    private List<Clase> clases = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Clase clase);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setClases(List<Clase> clases) {
        this.clases = clases;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ClaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_clase, parent, false);
        return new ClaseViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ClaseViewHolder holder, int position) {
        Clase current = clases.get(position);
        holder.textView.setText(current.nombre);
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(current);
        });
    }

    @Override
    public int getItemCount() { return clases.size(); }

    static class ClaseViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        public ClaseViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.tvNombreClase);
        }
    }
}