package com.example.pristupdomacimaapp

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.widget.TextView
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.CoreMatchers.not
import org.hamcrest.CoreMatchers.startsWith
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IgreTest {
    private fun dugme(id: Int) = onView(withId(id)).perform(scrollTo(), click())

    private fun rezultat(igra: String, ishod: String) {
        dugme(R.id.btnGotovo)
        onView(withId(R.id.nazivIgre)).check(matches(withText(igra)))
        onView(withId(R.id.trenutniRezultat)).check(matches(withText("Rezultat: $ishod")))
    }

    @Test fun monopol() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.btnMonopol)).perform(click())
            rezultat("Monopol", "Zbir: 0")
            pressBack()
            dugme(R.id.roll_button)
            fun broj(id: Int): Int {
                var broj = 0
                onView(withId(id)).check { view, _ ->
                    broj = view.contentDescription.toString().substringAfter(": ").toInt()
                    assertTrue(broj in 1..6)
                }
                return broj
            }
            val a = broj(R.id.dice_image1)
            val b = broj(R.id.dice_image2)
            scenario.recreate()
            assertEquals(a, broj(R.id.dice_image1))
            assertEquals(b, broj(R.id.dice_image2))
            onView(withId(R.id.result_text)).check(matches(withText((a + b).toString())))
            rezultat("Monopol", "Zbir: ${a + b}")
            scenario.recreate()
            onView(withId(R.id.trenutniRezultat)).check(matches(withText("Rezultat: Zbir: ${a + b}")))
        }
    }

    @Test fun tekst() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.btnTekst)).perform(click())
            rezultat("Prikaz teksta", "Nije izabrana opcija")
            pressBack()
            fun izbor(broj: Int) {
                onView(withId(R.id.choosen_text)).perform(scrollTo(), replaceText("$broj"), closeSoftKeyboard())
                dugme(R.id.choose_btn)
            }
            listOf("Lorem", "Suspendisse", "Mauris").forEachIndexed { i, pocetak ->
                izbor(i + 1)
                onView(withId(R.id.scrolltext_text)).check(matches(withText(startsWith(pocetak))))
            }
            izbor(4)
            onView(withId(R.id.choosen_text)).check(matches(hasErrorText("Unesi broj od 1 do 3")))
            scenario.recreate()
            onView(withId(R.id.scrolltext_text)).check(matches(withText(startsWith("Mauris"))))
            rezultat("Prikaz teksta", "Izabrana opcija: 3")
        }
    }

    private fun potez(broj: Int, igrac: Int) {
        onView(withId(R.id.unesipolje)).perform(scrollTo(), replaceText("$broj"), closeSoftKeyboard())
        dugme(igrac)
    }

    @Test fun iksOks() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.btnIksOks)).perform(click())
            potez(0, R.id.plavi_button)
            onView(withId(R.id.unesipolje)).check(matches(hasErrorText("Unesi broj od 1 do 9")))
            for (i in 1..3) potez(i, R.id.plavi_button)
            scenario.recreate()
            onView(withId(R.id.p2_id)).check { view, _ ->
                assertEquals(Color.rgb(0, 128, 255), (view.background as ColorDrawable).color)
            }
            rezultat("IksOks", "pobedio PLAVI")
            pressBack()
            dugme(R.id.novapartija)
            scenario.recreate()
            onView(withId(R.id.rezultat)).check(matches(withText("Prethodna partija: pobedio PLAVI")))
            rezultat("IksOks", "nerešeno")
            pressBack()
            for (i in listOf(3, 5, 7)) potez(i, R.id.crveni_button)
            rezultat("IksOks", "pobedio CRVENI")
            pressBack()
            dugme(R.id.btnNazad)
            onView(withId(R.id.tvPoruka)).check(matches(withText("Vratili ste se iz igre: IksOks\nRezultat: pobedio CRVENI")))
        }
    }

    @Test fun tajmer() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.btnIksOks)).perform(click())
            Thread.sleep(3200)
            scenario.recreate()
            scenario.onActivity {
                val vreme = it.findViewById<TextView>(R.id.vreme).text.toString()
                assertTrue(vreme.substringAfter(": ").substringBefore(" ").toInt() in 1..58)
            }
            Thread.sleep(58000)
            onView(withId(R.id.vreme)).check(matches(withText("Preostalo vreme: 0 s")))
            onView(withId(R.id.plavi_button)).check(matches(not(isEnabled())))
            dugme(R.id.novapartija)
            onView(withId(R.id.plavi_button)).check(matches(isEnabled()))
            onView(withId(R.id.vreme)).check(matches(not(withText("Preostalo vreme: 0 s"))))
        }
    }
}
