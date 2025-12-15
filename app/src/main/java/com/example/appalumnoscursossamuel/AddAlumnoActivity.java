package com.example.appalumnoscursossamuel;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.example.appalumnoscursossamuel.database.AppDatabase;
import com.example.appalumnoscursossamuel.entities.Alumno;
import com.example.appalumnoscursossamuel.entities.Clase;

public class AddAlumnoActivity extends AppCompatActivity {
    private Spinner spinner;
    private AppDatabase db;
    private int preselectedClaseId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_alumno);

        db = AppDatabase.getDatabase(this);
        spinner = findViewById(R.id.spinnerClases);
        EditText etNombre = findViewById(R.id.etNombreAlumno);
        Button btnGuardar = findViewById(R.id.btnGuardarAlumno);

        preselectedClaseId = getIntent().getIntExtra("CLASE_ID_PRESELECTED", -1);

        db.claseDao().getAllClases().observe(this, clases -> {
            ArrayAdapter<Clase> adapter = new ArrayAdapter<>(this,
                    android.R.layout.simple_spinner_item, clases);
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinner.setAdapter(adapter);

            if (preselectedClaseId != -1) {
                for (int i = 0; i < clases.size(); i++) {
                    if (clases.get(i).id == preselectedClaseId) {
                        spinner.setSelection(i);
                        spinner.setEnabled(false);
                        break;
                    }
                }
            }
        });

        btnGuardar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString();
            Clase claseSeleccionada = (Clase) spinner.getSelectedItem();

            if (claseSeleccionada != null && !nombre.isEmpty()) {
                AppDatabase.databaseWriteExecutor.execute(() -> {
                    Alumno nuevoAlumno = new Alumno(nombre, claseSeleccionada.id);
                    db.alumnoDao().insert(nuevoAlumno);
                    finish();
                });
            }
        });
    }
}