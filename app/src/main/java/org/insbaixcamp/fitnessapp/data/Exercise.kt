package org.insbaixcamp.fitnessapp.data

// Molle o plantilla de cada exercici individual que arriba des de l'API
data class Exercise(
    val exerciseId: String,          // Identificador únic (DNI de l'exercici, usat per 'distinctBy' i 'key')
    val name: String,                // Nom de l'exercici
    val gifUrl: String,              // Enllaç web a la imatge/GIF animat que carrega Coil
    val bodyParts: List<String>,     // Parts del cos treballades
    val equipments: List<String>,    // Material necessari (mancuernes, barra, pes corporal...)
    val targetMuscles: List<String>, // Músculs principals implicats
    val instructions: List<String>   // Passos detallats per fer bé l'exercici
)

// Informació de control per a la paginació (el "punt de llibre" de l'API)
data class ExerciseMeta(
    val total: Int,                  // Nombre total d'exercicis disponibles al servidor
    val hasNextPage: Boolean,        // Indica si encara queden més pàgines per demanar
    val nextCursor: String?          // Codi que indica per on continuar a la següent petició
)

// Estructura completa de la resposta que retorna el servidor en format JSON
data class ExerciseResponse(
    val success: Boolean,            // Indica si l'API ha processat la petició correctament
    val meta: ExerciseMeta,          // Dades de paginació
    val data: List<Exercise>         // Llista amb els 25 exercicis d'aquesta tanda
)