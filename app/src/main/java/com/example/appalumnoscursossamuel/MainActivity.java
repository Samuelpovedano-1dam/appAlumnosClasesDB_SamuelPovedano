package com.example.appalumnoscursossamuel;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.example.appalumnoscursossamuel.adapters.ClaseAdapter;
import com.example.appalumnoscursossamuel.database.AppDatabase;
import com.example.appalumnoscursossamuel.entities.Clase;

public class MainActivity extends AppCompatActivity {
    private AppDatabase db;
    private ClaseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getDatabase(this);
        adapter = new ClaseAdapter();

        // Configurar RecyclerView (El LayoutManager ya está en el XML ahora)
        RecyclerView recyclerView = findViewById(R.id.recyclerClases);
        recyclerView.setAdapter(adapter);

        // Observar Clases y actualizar lista
        db.claseDao().getAllClases().observe(this, clases -> {
            adapter.setClases(clases);
        });

        // Click en una Clase -> Ir a ver sus alumnos
        adapter.setOnItemClickListener(clase -> {
            Intent intent = new Intent(MainActivity.this, AlumnosActivity.class);
            intent.putExtra("CLASE_ID", clase.id);
            startActivity(intent);
        });

        // --- BOTONES DE LA BARRA INFERIOR ---

        // 1. Botón "Nueva Clase"
        Button btnNuevaClase = findViewById(R.id.btnNuevaClase);
        btnNuevaClase.setOnClickListener(v -> mostrarDialogoCrearClase());

        // 2. Botón "Nuevo Alumno"
        Button btnNuevoAlumno = findViewById(R.id.btnNuevoAlumno);
        btnNuevoAlumno.setOnClickListener(v -> {
            // Abrimos la pantalla de crear alumno SIN pasar ID.
            // Esto hará que el Spinner se muestre habilitado con todas las clases.
            Intent intent = new Intent(MainActivity.this, AddAlumnoActivity.class);
            startActivity(intent);
        });
    }

    private void mostrarDialogoCrearClase() {
        EditText input = new EditText(this);
        input.setHint("Nombre de la clase (Ej: Matemáticas)");
        input.setPadding(50, 50, 50, 50); // Un poco de margen para que se vea mejor

        new AlertDialog.Builder(this)
                .setTitle("Nueva Clase")
                .setMessage("Escribe el nombre de la asignatura:")
                .setView(input)
                .setPositiveButton("Guardar", (dialog, which) -> {
                    String nombre = input.getText().toString();
                    if (!nombre.isEmpty()) {
                        AppDatabase.databaseWriteExecutor.execute(() -> {
                            db.claseDao().insert(new Clase(nombre));
                        });
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}