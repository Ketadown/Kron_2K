package com.example.kron_2k.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Main Room database for the Kron_2K application (singleton).
 */
@Database(
    entities = [Professional::class, Appointment::class],
    version = 1,
    exportSchema = false
)
abstract class Kron2kDataBase : RoomDatabase() {

    /**
     * Returns the DAO used to query and mutate professionals and appointments.
     */
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: Kron2kDataBase? = null

        /**
         * Returns the unique database instance, creating it if needed.
         *
         * @param context Application context used by Room.
         * @return The singleton [Kron2kDataBase] instance.
         */
        fun getDatabase(context: Context): Kron2kDataBase {
            return INSTANCE ?: synchronized(this) {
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
