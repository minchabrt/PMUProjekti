package com.example.pristupdomacimaapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import android.widget.ImageView

class MonopolFragment : Fragment(R.layout.fragment_monopol) {
    private val model: MonopolViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val slike = listOf(
            R.drawable.empty_dice, R.drawable.dice_1, R.drawable.dice_2,
            R.drawable.dice_3, R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
        )

        fun prikaziKocku(id: Int, broj: Int) {
            val slika = view.findViewById<ImageView>(id)
            slika.setImageResource(slike[broj])
            slika.contentDescription = getString(R.string.kocka, broj)
        }

        fun prikaziBacanje() {
            prikaziKocku(R.id.dice_image1, model.prva)
            prikaziKocku(R.id.dice_image2, model.druga)
            view.findViewById<TextView>(R.id.result_text).text = getString(R.string.broj, model.zbir)
        }

        prikaziBacanje()
        view.findViewById<Button>(R.id.roll_button).setOnClickListener {
            model.baci()
            prikaziBacanje()
        }
        poveziNavigaciju(view, R.id.action_monopol_to_naslov) {
            getString(R.string.zbir_kockica, model.zbir)
        }
    }
}
