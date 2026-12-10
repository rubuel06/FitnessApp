package org.insbaixcamp.fitnessapp.data

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

// Interfície que defineix quines peticions web pot fer l'app a l'API d'ExerciseDB
interface ExerciseDbApi {

    // Petició GET per demanar la llista d'exercicis paginada (Punt 1 dels apunts)
    @GET("api/v1/exercises")
    fun getExercises(
        // Nombre màxim d'exercicis per petició (25 per defecte). Genera '?limit=25'
        @Query("limit") limit: Int = 25,
        // Cursor que indica des d'on continuar. Si és null, Retrofit omet aquest paràmetre
        @Query("after") after: String? = null
    ): Call<ExerciseResponse>

    // Petició GET per buscar exercicis per nom (la mantenim per si la fas servir al cercador)
    @GET("api/v1/exercises/search")
    fun searchExercises(
        @Query("search") query: String
    ): Call<ExerciseResponse>
}