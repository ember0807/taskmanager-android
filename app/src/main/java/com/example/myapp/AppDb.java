package com.example.myapp;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

@Database(entities = {User.class, Task.class}, version = 1)
public abstract class AppDb extends RoomDatabase {
    public abstract AppDao appDao();
    private static AppDb instance;

    public static AppDb getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDb.class, "task_db").allowMainThreadQueries().build();
        }
        return instance;
    }
}
