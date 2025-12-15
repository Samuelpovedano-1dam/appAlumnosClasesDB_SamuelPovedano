package com.example.appalumnoscursossamuel.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appalumnoscursossamuel.R;
import com.example.appalumnoscursossamuel.entities.Alumno;
import java.util.ArrayList;
import java.util.List;

public class AlumnoAdapter extends RecyclerView.Adapter<AlumnoAdapter.AlumnoViewHolder> {

    private List<Alumno> alumnos = new ArrayList<>();

    public void setAlumnos(List<Alumno> alumnos) {
        this.alumnos = alumnos;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AlumnoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_alumno, parent, false);
        return new AlumnoViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull AlumnoViewHolder holder, int position) {
        Alumno current = alumnos.get(position);
        holder.textView.setText(current.nombre);
    }

    @Override
    public int getItemCount() { return alumnos.size(); }

    static class AlumnoViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        public AlumnoViewHolder(View itemView) {
            super(itemView);
            textView = itemView.findViewById(R.id.tvNombreAlumno);
        }
    }
}