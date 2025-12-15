package com.example.appalumnoscursossamuel.entities;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "alumnos",
        foreignKeys = @ForeignKey(entity = Clase.class,
                parentColumns = "id",
                childColumns = "claseId",
                onDelete = ForeignKey.CASCADE))
public class Alumno {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nombre;
    public int claseId;

    public Alumno(String nombre, int claseId) {
        this.nombre = nombre;
        this.claseId = claseId;
    }
}