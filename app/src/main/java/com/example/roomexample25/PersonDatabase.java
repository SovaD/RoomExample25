package com.example.roomexample25;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Person.class}, version = 1)
public abstract class PersonDatabase extends RoomDatabase {
    public abstract PersonDao getPersonDao();

    private  static volatile PersonDatabase INSTANCE;

    public static PersonDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (PersonDatabase.class) { // Synchronized block for thread safety
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    PersonDatabase.class, "personDB")
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
