package com.example.appalumnoscursossamuel.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.appalumnoscursossamuel.entities.Alumno;
import java.util.List;

@Dao
public interface AlumnoDao {
    @Insert
    void insert(Alumno alumno);

    @Query("SELECT * FROM alumnos WHERE claseId = :claseId ORDER BY nombre ASC")
    LiveData<List<Alumno>> getAlumnosByClase(int claseId);
}