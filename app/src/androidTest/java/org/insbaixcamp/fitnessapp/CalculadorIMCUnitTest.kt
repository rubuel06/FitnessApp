package org.insbaixcamp.fitnessapp

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.insbaixcamp.fitnessapp.tool.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CalculadorIMCUnitTest {

    @Test
    fun testCalcularIMC() {
        val pes = 70.0
        val alçada = 170
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(70.0 / (1.70 * 1.70), imc, 0.01)
    }

    @Test
    fun testCalcularIMC2() {
        val pes = 70.0
        val alçada = 170
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(70.0 / (1.70 * 1.70), imc, 0.01)
    }
}