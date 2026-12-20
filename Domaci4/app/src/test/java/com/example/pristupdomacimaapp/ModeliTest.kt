package com.example.pristupdomacimaapp

import org.junit.Assert.*
import org.junit.Test

class ModeliTest {
    @Test fun kockiceIZbir() {
        val model = MonopolViewModel()
        assertEquals(0, model.zbir)
        repeat(1000) {
            model.baci()
            assertTrue(model.prva in 1..6)
            assertTrue(model.druga in 1..6)
            assertEquals(model.prva + model.druga, model.zbir)
        }
    }

    @Test fun neispravanUnosNeMenjaIzbor() {
        val model = TekstViewModel()
        assertNull(model.opcija)
        for (broj in 1..3) {
            assertTrue(model.izaberi(broj))
            for (greska in listOf(null, -1, 0, 4, 10)) {
                assertFalse(model.izaberi(greska))
                assertEquals(broj, model.opcija)
            }
        }
    }

    @Test fun fabrikaPrenosiObaArgumenta() {
        val fabrika = RezultatViewModelFactory("Monopol", "Zbir: 9")
        val model = fabrika.create(RezultatViewModel::class.java)
        assertEquals("Monopol", model.igra)
        assertEquals("Zbir: 9", model.rezultat)
    }
}
