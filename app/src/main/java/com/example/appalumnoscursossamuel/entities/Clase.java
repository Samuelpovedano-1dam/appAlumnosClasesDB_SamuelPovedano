package com.example.appalumnoscursossamuel.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "clases")
public class Clase {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String nombre;

    public Clase(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}