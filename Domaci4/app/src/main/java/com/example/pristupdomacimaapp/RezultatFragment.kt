package com.example.pristupdomacimaapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.pristupdomacimaapp.databinding.FragmentRezultatBinding

class RezultatFragment : Fragment(R.layout.fragment_rezultat) {
    private val model: RezultatViewModel by viewModels {
        val paket = requireArguments()
        RezultatViewModelFactory(
            requireNotNull(paket.getString("igra")),
            requireNotNull(paket.getString("rezultat"))
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        FragmentRezultatBinding.bind(view).viewModel = model
    }
}

fun Fragment.poveziNavigaciju(view: View, nazad: Int, rezultat: () -> String) {
    fun otvori(odrediste: Int) {
        val nav = findNavController()
        val paket = Bundle().apply {
            putString("igra", requireNotNull(nav.currentDestination?.label).toString())
            putString("rezultat", rezultat())
        }
        nav.navigate(odrediste, paket)
    }

    view.findViewById<View>(R.id.btnGotovo).setOnClickListener { otvori(R.id.rezultatFragment) }
    view.findViewById<View>(R.id.btnNazad).setOnClickListener { otvori(nazad) }
}
