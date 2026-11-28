package com.enaitzdam.roomcotxeszero.afegirCotxe

import android.content.Context
import androidx.lifecycle.ViewModel
import com.enaitzdam.roomcotxeszero.Repositori
import com.enaitzdam.roomcotxeszero.data.Cotxe
import com.enaitzdam.roomcotxeszero.data.Tractor

class afegirCotxeViewModel : ViewModel() {

    fun nouCotxe(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val cotxeVM = Cotxe(any, combustible, marca, cavalls)
        Repositori.inserirCotxe(context, cotxeVM)
    }

    fun nouTractor(context: Context, any: Int, combustible: String, marca: String, cavalls: Int) {
        val tractorVM = Tractor(any, combustible, marca, cavalls)
        Repositori.inserirTractor(context, tractorVM)
    }
}