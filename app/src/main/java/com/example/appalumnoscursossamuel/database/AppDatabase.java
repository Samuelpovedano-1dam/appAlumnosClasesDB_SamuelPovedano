package com.example.appalumnoscursossamuel.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import com.example.appalumnoscursossamuel.dao.AlumnoDao;
import com.example.appalumnoscursossamuel.dao.ClaseDao;
import com.example.appalumnoscursossamuel.entities.Alumno;
import com.example.appalumnoscursossamuel.entities.Clase;

@Database(entities = {Clase.class, Alumno.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public abstract ClaseDao claseDao();
    public abstract AlumnoDao alumnoDao();

    private static volatile AppDatabase INSTANCE;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(4);

    public static AppDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    AppDatabase.class, "escuela_database")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}