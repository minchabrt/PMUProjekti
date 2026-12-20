package com.example.pristupdomacimaapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import android.graphics.Color
import android.widget.EditText
import android.widget.Toast
import com.example.pristupdomacimaapp.IksOksViewModel.Igrac

class IksOksFragment : Fragment(R.layout.fragment_iks_oks) {
    private val model: IksOksViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val polja = listOf(
            R.id.p1_id, R.id.p2_id, R.id.p3_id,
            R.id.p4_id, R.id.p5_id, R.id.p6_id,
            R.id.p7_id, R.id.p8_id, R.id.p9_id
        ).map { view.findViewById<TextView>(it) }
        val unos = view.findViewById<EditText>(R.id.unesipolje)
        val plavi = view.findViewById<Button>(R.id.plavi_button)
        val crveni = view.findViewById<Button>(R.id.crveni_button)
        val vreme = view.findViewById<TextView>(R.id.vreme)
        val prethodna = view.findViewById<TextView>(R.id.rezultat)

        fun prikaziPartiju() {
            polja.forEachIndexed { i, polje ->
                val boja = when (model.igracNaPolju(i + 1)) {
                    Igrac.PLAVI -> Color.rgb(0, 128, 255)
                    Igrac.CRVENI -> Color.rgb(243, 33, 33)
                    null -> Color.WHITE
                }
                polje.setBackgroundColor(boja)
            }
            prethodna.text = model.prethodniRezultat?.let { getString(R.string.prethodna, it) }
        }

        fun odigraj(igrac: Igrac) {
            if (model.oboji(unos.text.toString().toIntOrNull(), igrac)) {
                unos.text.clear()
                prikaziPartiju()
            } else {
                unos.error = getString(R.string.greska_polje)
            }
        }

        prikaziPartiju()
        plavi.setOnClickListener { odigraj(Igrac.PLAVI) }
        crveni.setOnClickListener { odigraj(Igrac.CRVENI) }
        view.findViewById<Button>(R.id.novapartija).setOnClickListener {
            model.novaPartija()
            unos.text.clear()
            unos.error = null
            prikaziPartiju()
        }
        model.sekunde.observe(viewLifecycleOwner) { sekunde ->
            vreme.text = getString(R.string.vreme, sekunde)
            unos.isEnabled = sekunde > 0
            plavi.isEnabled = sekunde > 0
            crveni.isEnabled = sekunde > 0
            if (sekunde == 0 && model.preuzmiPoruku()) {
                Toast.makeText(requireContext(), R.string.istek, Toast.LENGTH_SHORT).show()
            }
        }
        poveziNavigaciju(view, R.id.action_iksOks_to_naslov) { model.rezultat() }
    }
}
