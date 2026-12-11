package org.insbaixcamp.fitnessapp.tool

import kotlin.math.round

// Classe d'utilitat per realitzar càlculs relacionats amb la salut i el fitness
class CalculadoraIMC {

    // Permet cridar la funció directament (CalculadoraIMC.calcularIMC(...)) sense haver de crear un objecte
    companion object {

        // Calcula l'Índex de Massa Corporal (IMC) amb dos decimals a partir del pes (kg) i l'alçada (cm)
        fun calcularIMC(pes: Double, alçada: Int): Double {
            // Si l'alçada és zero/negativa o el pes és negatiu, retornem 0.0 per evitar errors
            if (!pes.isFinite() || pes <= 0.0 || alçada <= 0) {
                return 0.0
            }
            // Convertim l'alçada de centímetres a metres (ex: 170 cm -> 1.70 m)
            val alturaMetros = alçada.toDouble() / 100

            // Apliquem la fórmula estàndard: pes / alçada²
            val imc = pes / (alturaMetros * alturaMetros)

            // Arrodonim el resultat a dos decimals (ex: 24.22)
            return round(imc * 100) / 100
        }
    }
}