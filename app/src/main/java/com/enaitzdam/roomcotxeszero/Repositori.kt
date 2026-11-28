package com.enaitzdam.roomcotxeszero

import android.content.Context
import androidx.lifecycle.LiveData
import com.enaitzdam.roomcotxeszero.data.Cotxe
import com.enaitzdam.roomcotxeszero.data.Tractor
import com.enaitzdam.roomcotxeszero.data.dataBase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers.IO
import kotlinx.coroutines.launch

class Repositori {
    companion object {
        var repositori_database: dataBase? = null

        fun initializeDB(context: Context): dataBase {
            return dataBase.getDatabase(context)
        }

        // --- COTXES ---
        fun inserirCotxe(context: Context, cotxe: Cotxe) {
            repositori_database = initializeDB(context)
            CoroutineScope(IO).launch {
                repositori_database!!.cotxeDao().afegirCotxe(cotxe)
            }
        }

        fun obtenirCotxes(context: Context): LiveData<List<Cotxe>> {
            repositori_database = initializeDB(context)
            return repositori_database!!.cotxeDao().obtenirCotxes()
        }

        // --- TRACTORS ---
        fun inserirTractor(context: Context, tractor: Tractor) {
            repositori_database = initializeDB(context)
            CoroutineScope(IO).launch {
                repositori_database!!.tractorDao().afegirTractor(tractor)
            }
        }

        fun obtenirTractors(context: Context): LiveData<List<Tractor>> {
            repositori_database = initializeDB(context)
            return repositori_database!!.tractorDao().obtenirTractors()
        }
    }
}