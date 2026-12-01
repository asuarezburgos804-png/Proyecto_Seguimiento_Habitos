package com.example.proyecto_seguimiento_habitos

import com.example.proyecto_seguimiento_habitos.modelo.*
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

// Pruebas de ordenar hábitos (#12) y de la frase del día (#28)
class OrdenYFrasesTest {

    @Test
    fun ordenados_respetaLaPosicionElegida() {
        val lista = listOf(
            Habito(id = "a", orden = 2),
            Habito(id = "b", orden = 0),
            Habito(id = "c", orden = 1)
        )
        assertEquals(listOf("b", "c", "a"), ordenados(lista).map { it.id })
    }

    @Test
    fun ordenados_losSinPosicionVanAlFinalEnSuOrden() {
        val lista = listOf(
            Habito(id = "nuevo1"),            // orden -1
            Habito(id = "a", orden = 1),
            Habito(id = "nuevo2"),            // orden -1
            Habito(id = "b", orden = 0)
        )
        assertEquals(listOf("b", "a", "nuevo1", "nuevo2"), ordenados(lista).map { it.id })
    }

    @Test
    fun mover_haciaAbajoYHaciaArriba() {
        val lista = listOf("a", "b", "c", "d")
        assertEquals(listOf("b", "c", "a", "d"), mover(lista, 0, 2))
        assertEquals(listOf("d", "a", "b", "c"), mover(lista, 3, 0))
    }

    @Test
    fun fraseDelDia_siempreEsUnaDeLaLista() {
        val frase = fraseDelDia()
        assertTrue(FRASES.contains(frase))
        assertEquals(frase, fraseDelDia())   // el mismo día sale la misma frase
    }
}
