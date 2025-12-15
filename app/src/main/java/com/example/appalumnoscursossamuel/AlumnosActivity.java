package com.example.appalumnoscursossamuel;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appalumnoscursossamuel.adapters.AlumnoAdapter;
import com.example.appalumnoscursossamuel.database.AppDatabase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class AlumnosActivity extends AppCompatActivity {
    private AppDatabase db;
    private AlumnoAdapter adapter;
    private int claseId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alumnos);

        claseId = getIntent().getIntExtra("CLASE_ID", -1);
        db = AppDatabase.getDatabase(this);
        adapter = new AlumnoAdapter();

        RecyclerView recyclerView = findViewById(R.id.recyclerAlumnos);
        recyclerView.setAdapter(adapter);

        if (claseId != -1) {
            db.alumnoDao().getAlumnosByClase(claseId).observe(this, alumnos -> {
                adapter.setAlumnos(alumnos);
            });
        }

        FloatingActionButton fab = findViewById(R.id.fabAddAlumno);
        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddAlumnoActivity.class);
            intent.putExtra("CLASE_ID_PRESELECTED", claseId);
            startActivity(intent);
        });
    }
}