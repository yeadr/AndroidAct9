package com.enaitzdam.roomcotxeszero.llistatCotxes

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.enaitzdam.roomcotxeszero.Repositori
import com.enaitzdam.roomcotxeszero.data.Cotxe
import com.enaitzdam.roomcotxeszero.data.Tractor

class llistarCotxesViewModel : ViewModel() {

    private var _llistat_cotxes: LiveData<List<Cotxe>>? = null
    val llistat_cotxes: LiveData<List<Cotxe>>?
        get() = _llistat_cotxes

    private var _llistat_tractors: LiveData<List<Tractor>>? = null
    val llistat_tractors: LiveData<List<Tractor>>?
        get() = _llistat_tractors

    fun llistar_cotxes(context: Context) {
        _llistat_cotxes = Repositori.obtenirCotxes(context)
    }

    fun llistar_tractors(context: Context) {
        _llistat_tractors = Repositori.obtenirTractors(context)
    }
}