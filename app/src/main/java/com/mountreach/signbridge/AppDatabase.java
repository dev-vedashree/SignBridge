package com.mountreach.signbridge;

import android.content.Context;


import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities ={User.class},version=1,exportSchema = false)
    public abstract class AppDatabase extends RoomDatabase{
        private static AppDatabase INSTANCE;
        public abstract UserDataAccessObject userDataAccessObject();
        public static synchronized AppDatabase getInstance(Context context){
            if (INSTANCE==null){
                INSTANCE= Room.databaseBuilder(context.getApplicationContext(),AppDatabase.class,"user_database").build();

            }
            return INSTANCE;
        }
    }

