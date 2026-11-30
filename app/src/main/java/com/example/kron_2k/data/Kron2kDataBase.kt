package com.example.kron_2k.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [User::class, Event::class],
    version = 1,
    exportSchema = false
)

abstract class Kron2kDataBase : RoomDatabase() {

    abstract fun appDao() : AppDao

    companion object{
        @Volatile
        private var INSTANCE: Kron2kDataBase? = null

        fun getDatabase(context: Context): Any {
            return INSTANCE?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    Kron2kDataBase::class.java,
                    "kron2k_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
