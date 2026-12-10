package org.insbaixcamp.fitnessappb.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.insbaixcamp.fitnessapp.data.Exercise
import org.insbaixcamp.fitnessapp.data.ExerciseApiClient
import org.insbaixcamp.fitnessapp.data.ExerciseResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// El ViewModel conserva l'estat i el cursor entre peticions (Punt 2 dels apunts)
class TrainingViewModel : ViewModel() {

    // Punt de llibre que indica a l'API des d'on continuar a la següent petició
    private var nextCursor: String? = null

    // Indica si encara queden més pàgines per descarregar al servidor
    private var hasNextPage = true

    // Llista observable d'exercicis: la pantalla la pot llegir, però només aquest ViewModel la pot modificar ('private set')
    var exercises by mutableStateOf<List<Exercise>>(emptyList())
        private set

    // Interruptor per saber si hi ha una petició en curs i mostrar la rodeta de càrrega
    var isLoading by mutableStateOf(false)
        private set

    // Guarda el missatge d'error si falla la connexió (null si tot va bé)
    var error by mutableStateOf<String?>(null)
        private set

    // En crear-se el ViewModel, carreguem automàticament els primers 25 exercicis
    init {
        loadMore()
    }

    // Funció que demana una nova tanda de 25 exercicis a l'API
    fun loadMore() {
        // Si ja estem carregant o no queden més pàgines ('hasNextPage == false'), no fem cap petició
        if (isLoading || !hasNextPage) return

        isLoading = true
        error = null

        // Demanem 25 exercicis passant el cursor actual (a la 1a petició és null)
        ExerciseApiClient.service.getExercises(25, nextCursor)
            .enqueue(object : Callback<ExerciseResponse> {
                override fun onResponse(
                    call: Call<ExerciseResponse>,
                    response: Response<ExerciseResponse>
                ) {
                    val body = response.body()
                    if (response.isSuccessful && body != null) {
                        // L'operador '+' suma els exercicis anteriors amb els nous sense esborrar-los.
                        // 'distinctBy' evita duplicats comprovant l'identificador únic de cada exercici.
                        exercises = (exercises + body.data)
                            .distinctBy { it.exerciseId }

                        // Actualitzem el cursor per a la pròxima tanda i comprovem si queden més pàgines
                        nextCursor = body.meta.nextCursor
                        hasNextPage = body.meta.hasNextPage && nextCursor != null
                    } else {
                        error = "Error HTTP: ${response.code()}"
                    }
                    isLoading = false
                }

                override fun onFailure(call: Call<ExerciseResponse>, t: Throwable) {
                    error = t.message ?: "Error de connexió"
                    isLoading = false
                }
            })
    }
}