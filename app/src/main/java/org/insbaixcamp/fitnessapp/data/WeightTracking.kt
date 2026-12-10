package org.insbaixcamp.fitnessapp.data

// Classe de dades que representa un registre individual de l'historial de pes de l'usuari
data class WeightTracking(
    var pes: Double,   // Pes enregistrat en quilograms (kg)
    var data: Long     // Data i hora del registre en mil·lisegons (Timestamp)
)