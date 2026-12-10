package org.insbaixcamp.fitnessapp.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// 'object' crea una instància única (Singleton) per a tota l'app: no cal crear-ne una de nova a cada petició
object ExerciseApiClient {

    // Construïm i configurem el client de Retrofit (el missatger)
    private val retrofit = Retrofit.Builder()
        // 1. Adreça base del servidor d'ExerciseDB (on anirem a buscar els exercicis)
        .baseUrl("https://oss.exercisedb.dev/")
        // 2. Afegim el traductor Gson: converteix el text cru (JSON) del servidor en objectes Kotlin
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()

    // 3. Fabriquem la implementació real de la nostra interfície 'ExerciseDbApi'
    // Aquesta variable 'service' és la que fem servir al ViewModel per fer les crides (ex: service.getExercises)
    val service: ExerciseDbApi =
        retrofit.create(ExerciseDbApi::class.java)
}