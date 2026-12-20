package com.example.pristupdomacimaapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import android.view.inputmethod.InputMethodManager
import android.widget.EditText

class TekstFragment : Fragment(R.layout.fragment_tekst) {
    private val model: TekstViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val tekst = view.findViewById<TextView>(R.id.scrolltext_text)
        val unos = view.findViewById<EditText>(R.id.choosen_text)
        val tekstovi = resources.getStringArray(R.array.tekstovi)

        fun prikaziTekst() {
            model.opcija?.let { tekst.text = tekstovi[it - 1] }
        }

        prikaziTekst()
        view.findViewById<Button>(R.id.choose_btn).setOnClickListener {
            if (model.izaberi(unos.text.toString().toIntOrNull())) {
                prikaziTekst()
                unos.text.clear()
                requireContext().getSystemService(InputMethodManager::class.java)
                    ?.hideSoftInputFromWindow(view.windowToken, 0)
            } else {
                unos.error = getString(R.string.greska_tekst)
            }
        }
        poveziNavigaciju(view, R.id.action_tekst_to_naslov) {
            model.opcija?.let { getString(R.string.opcija, it) } ?: getString(R.string.bez_opcije)
        }
    }
}
