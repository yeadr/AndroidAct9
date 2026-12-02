package com.enaitzdam.roomcotxeszero.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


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
            return INSTANCE ?: synchronized(this) {
                val instance = buildDatabase(context)
                INSTANCE = instance
                instance
            }
        }

        private fun buildDatabase(context: Context): dataBase {
            return Room.databaseBuilder(
                context.applicationContext,
                dataBase::class.java,
                "cotxes_database"
            )
                .fallbackToDestructiveMigration()
                // Pasamos el context al Callback
                .addCallback(DatabaseCallback(context))
                .build()
        }
    }

    // Recibimos el context en el constructor
    private class DatabaseCallback(private val context: Context) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            // Usamos getDatabase(context) para garantizar que INSTANCE no sea null
            CoroutineScope(Dispatchers.IO).launch {
                val dao = getDatabase(context).cotxeDao()
                populateDatabase(dao)
            }
        }

        suspend fun populateDatabase(tascaDao: CotxeDAO) {
            val dadesInicials = listOf(
                Cotxe(any = 2022, combustible = "Gasolina", marca = "Seat León", cavalls = 150),
                Cotxe(any = 2021, combustible = "Dièsel", marca = "Volkswagen Golf", cavalls = 115),
                Cotxe(any = 2023, combustible = "Híbrid", marca = "Toyota Corolla", cavalls = 140),
                Cotxe(any = 2024, combustible = "Elèctric", marca = "Tesla Model 3", cavalls = 283),
                Cotxe(any = 2019, combustible = "Gasolina", marca = "Ford Focus", cavalls = 125),
                Cotxe(any = 2020, combustible = "Dièsel", marca = "Audi A3", cavalls = 150),
                Cotxe(any = 2023, combustible = "Híbrid", marca = "Hyundai Tucson", cavalls = 230),
                Cotxe(any = 2018, combustible = "Gasolina", marca = "Peugeot 208", cavalls = 110)
            )
            tascaDao.insertAll(dadesInicials)
        }
    }
}
