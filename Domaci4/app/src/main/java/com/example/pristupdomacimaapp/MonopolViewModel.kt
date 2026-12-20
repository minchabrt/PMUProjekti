package com.example.pristupdomacimaapp

import androidx.lifecycle.ViewModel

class MonopolViewModel : ViewModel() {
    var prva = 0
        private set
    var druga = 0
        private set
    val zbir get() = prva + druga

    fun baci() {
        prva = (1..6).random()
        druga = (1..6).random()
    }
}
