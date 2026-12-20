package com.example.pristupdomacimaapp

import android.os.CountDownTimer
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class IksOksViewModel : ViewModel() {
    enum class Igrac { PLAVI, CRVENI }

    private val polja = mutableMapOf<Int, Igrac>()
    fun igracNaPolju(broj: Int) = polja[broj]

    var prethodniRezultat: String? = null
        private set

    private val linije = listOf(
        listOf(1, 2, 3), listOf(4, 5, 6), listOf(7, 8, 9),
        listOf(1, 4, 7), listOf(2, 5, 8), listOf(3, 6, 9),
        listOf(1, 5, 9), listOf(3, 5, 7)
    )

    fun rezultat(): String {
        for (linija in linije) {
            val igrac = polja[linija.first()] ?: continue
            if (linija.all { polja[it] == igrac }) return "pobedio $igrac"
        }
        return "nerešeno"
    }

    fun oboji(broj: Int?, igrac: Igrac): Boolean {
        if (broj == null || broj !in 1..9 || _sekunde.value == 0) return false
        polja[broj] = igrac
        return true
    }

    private val _sekunde = MutableLiveData(TRAJANJE)
    val sekunde: LiveData<Int> get() = _sekunde
    private var porukaCeka = false

    private val tajmer = object : CountDownTimer(TRAJANJE * 1000L, 1000L) {
        override fun onTick(millisUntilFinished: Long) {
            _sekunde.value = ((millisUntilFinished + 999) / 1000).toInt()
        }

        override fun onFinish() {
            porukaCeka = true
            _sekunde.value = 0
        }
    }.start()

    fun preuzmiPoruku(): Boolean {
        val prikazi = porukaCeka
        porukaCeka = false
        return prikazi
    }

    fun novaPartija() {
        prethodniRezultat = rezultat()
        polja.clear()
        tajmer.cancel()
        porukaCeka = false
        _sekunde.value = TRAJANJE
        tajmer.start()
    }

    override fun onCleared() {
        tajmer.cancel()
    }

    private companion object {
        const val TRAJANJE = 60
    }
}
