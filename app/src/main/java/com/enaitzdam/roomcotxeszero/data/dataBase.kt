package com.enaitzdam.roomcotxeszero.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Cotxe::class, Tractor::class],
    version = 2,
    exportSchema = false
)
abstract class dataBase : RoomDatabase() {

    abstract fun cotxeDao(): CotxeDAO
    abstract fun tractorDao(): TractorDAO

    companion object {
        @Volatile
        private var INSTANCE: dataBase? = null

        fun getDatabase(context: Context): dataBase {
            if (INSTANCE == null) {
                synchronized(this) {
                    INSTANCE = buildDatabase(context)
                }
            }
            return INSTANCE!!
        }

        private fun buildDatabase(context: Context): dataBase {
            return Room.databaseBuilder(
                context.applicationContext,
                dataBase::class.java,
                "cotxes_database"
            )
                .fallbackToDestructiveMigration() // Evita errors en canviar de versió 1 a 2
                .build()
        }
    }
}