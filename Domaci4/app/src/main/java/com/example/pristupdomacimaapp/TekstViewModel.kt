package com.example.pristupdomacimaapp

import androidx.lifecycle.ViewModel

class TekstViewModel : ViewModel() {
    var opcija: Int? = null
        private set

    fun izaberi(broj: Int?): Boolean {
        if (broj == null || broj !in 1..3) return false
        opcija = broj
        return true
    }
}
