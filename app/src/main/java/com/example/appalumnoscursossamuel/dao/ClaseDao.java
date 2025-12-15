package com.example.appalumnoscursossamuel.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.example.appalumnoscursossamuel.entities.Clase;
import java.util.List;

@Dao
public interface ClaseDao {
    @Insert
    void insert(Clase clase);

    @Query("SELECT * FROM clases")
    LiveData<List<Clase>> getAllClases();
}