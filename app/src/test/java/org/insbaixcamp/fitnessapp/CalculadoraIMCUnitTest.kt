package org.insbaixcamp.fitnessapp

import org.insbaixcamp.fitnessapp.tool.CalculadoraIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculadoraIMCUnitTest {

    //Activitat 1
    @Test
    fun testCalcularIMC_ValorsStandard() {
        val pes = 75.0
        val alçada = 175
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(24.49, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaBaixa() {
        val pes = 65.0
        val alçada = 110
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(53.72, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_AlçadaAlta() {
        val pes = 80.0
        val alçada = 230
        val imc = CalculadoraIMC.calcularIMC(pes, alçada)
        assertEquals(15.12, imc, 0.01)
    }

    @Test
    fun testCalcularIMC_PesVariat() {
        val imc1 = CalculadoraIMC.calcularIMC(pes = 60.0, alçada = 170)
        assertEquals(20.76, imc1, 0.01)

        val imc2 = CalculadoraIMC.calcularIMC(92.0, 185)
        assertEquals(26.88, imc2, 0.01)
    }

    @Test
    fun testCalcularIMC_PesZero() {
        val imc = CalculadoraIMC.calcularIMC(0.0, 180)
        assertEquals(0.0, imc, 0.0)
    }

    @Test
    fun testCalcularIMC_AlçadaZeroOInvalida() {
        val imcZero = CalculadoraIMC.calcularIMC(75.0, 0)
        assertEquals(0.0, imcZero, 0.0)

        val imcAlturaNegatiu = CalculadoraIMC.calcularIMC(75.0, -160)
        assertEquals(0.0, imcAlturaNegatiu, 0.0)
    }

    @Test
    fun testCalcularIMC_PesNegatiu() {
        val imcPesNegatiu = CalculadoraIMC.calcularIMC(-65.0, 175)
        assertEquals(0.0, imcPesNegatiu, 0.0)
    }


    //Activitat 2

    @Test
    fun calcularIMC_pes80Alcada200_retorna20() {
        // Arrange: prepara les dades
        val pes = 80.0
        val alcada = 200

        // Act: executa la funció
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert: comprova el resultat
        assertEquals(20.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_U01_PesDecimal() {
        // Arrange
        val pes = 72.5
        val alcada = 175

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(23.67, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_U02_Arrodoniment() {
        // Arrange
        val pes = 65.0
        val alcada = 173

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(21.72, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_U03_LimitPositiuMatematic() {
        // Arrange
        val pes = 1.0
        val alcada = 1

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(10000.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_U04_DuesEntradesNulles() {
        // Arrange
        val pes = 0.0
        val alcada = 0

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_U05_PesNegatiuProximAZero() {
        // Arrange
        val pes = -0.01
        val alcada = 180

        // Act
        val resultat = CalculadoraIMC.calcularIMC(pes, alcada)

        // Assert
        assertEquals(0.0, resultat, 0.000001)
    }




    //Activitat 4

    @Test
    fun testCalcularIMC_PesNaN() {
        val resultat = CalculadoraIMC.calcularIMC(Double.NaN, 172)
        assertEquals(0.0, resultat, 0.000001)
    }

    @Test
    fun testCalcularIMC_PesInfinitPositiu() {
        val resultat = CalculadoraIMC.calcularIMC(Double.POSITIVE_INFINITY, 172)
        assertEquals(0.0, resultat, 0.000001)
    }

}