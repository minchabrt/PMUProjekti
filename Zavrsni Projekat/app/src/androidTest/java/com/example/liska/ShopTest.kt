package com.example.liska

import android.widget.Spinner
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ShopTest {
    private fun input(id: Int, text: String) {
        onView(withId(id)).perform(scrollTo(), replaceText(text))
    }

    private fun awaitText(label: String) {
        for (i in 1..60) {
            try {
                onView(withText(label)).check(matches(isDisplayed()))
                return
            } catch (_: androidx.test.espresso.NoMatchingViewException) {
                Thread.sleep(150)
            }
        }
        onView(withText(label)).check(matches(isDisplayed()))
    }

    @Test fun catalogAndEditor() {
        val unique = "Pilea ${System.nanoTime() % 1000000}"
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            onView(withId(R.id.search)).perform(replaceText(unique))
            awaitText("Nema biljaka za ovu pretragu.")
            onView(withId(R.id.add)).perform(click())
            onView(withId(R.id.save)).perform(click())
            onView(withText(R.string.required)).check(matches(isDisplayed()))
            input(R.id.nameInput, unique)
            scenario.onActivity { it.findViewById<Spinner>(R.id.category).setSelection(2) }
            input(R.id.heightInput, "30")
            input(R.id.priceInput, "1250")
            input(R.id.stockInput, "7")
            input(R.id.descriptionInput, "Test nege")
            scenario.recreate()
            onView(withId(R.id.nameInput)).check(matches(withText(unique)))
            onView(withId(R.id.save)).perform(click())
            awaitText(unique)
            onView(withId(R.id.search)).perform(replaceText(unique.lowercase()))
            awaitText("Artikala: 1")
            awaitText("1.250 RSD")
            awaitText("Na stanju: 7")
            onView(withText(unique)).perform(click())
            awaitText(unique)
            scenario.onActivity { assertEquals(2, it.findViewById<Spinner>(R.id.category).selectedItemPosition) }
            onView(withId(R.id.descriptionInput)).check(matches(withText("Test nege")))
            input(R.id.priceInput, "1800")
            input(R.id.stockInput, "0")
            onView(withId(R.id.save)).perform(click())
            awaitText("1.800 RSD")
            awaitText("Nema na stanju")
            onView(withText(unique)).perform(click())
            awaitText(unique)
            onView(withId(R.id.delete)).perform(scrollTo(), click())
            onView(withText(R.string.cancel)).perform(click())
            onView(withId(R.id.delete)).perform(scrollTo(), click())
            onView(withId(android.R.id.button1)).perform(click())
            awaitText("Nema biljaka za ovu pretragu.")
            onView(withId(R.id.search)).perform(clearText())
        }
    }
}
