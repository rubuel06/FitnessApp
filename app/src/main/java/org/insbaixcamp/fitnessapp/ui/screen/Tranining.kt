package org.insbaixcamp.fitnessappb.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.insbaixcamp.fitnessapp.ui.component.ExerciseItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingScreen(
    // Si no ens passen un ViewModel des de fora, Compose el crea i el manté automàticament
    viewModel: TrainingViewModel = viewModel()
) {
    // Estat que controla la posició de desplaçament de la llista (punt 3 dels apunts)
    val listState = rememberLazyListState()

    // Detecta si l'usuari s'acosta al final (quan queden 5 exercicis per sota de l'últim visible)
    val nearEnd by remember(listState, viewModel) {
        derivedStateOf {
            val last = listState.layoutInfo.visibleItemsInfo
                .lastOrNull()?.index ?: -1
            val total = viewModel.exercises.size
            // Amb 25 exercicis, a l'índex 19 (exercici 20) es compleix 19 >= 25 - 6
            total > 0 && last >= 0 && last >= total - 6
        }
    }

    // Dispara la càrrega de la pàgina següent quan ens acostem al final i no hi ha errors ni càrrega activa
    LaunchedEffect(
        nearEnd,
        viewModel.exercises.size,
        viewModel.isLoading,
        viewModel.error
    ) {
        if (nearEnd && !viewModel.isLoading && viewModel.error == null) {
            viewModel.loadMore()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Exercicis (${viewModel.exercises.size})") }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Pintem cada exercici mantenint el disseny visual d'ExerciseItem
            items(
                items = viewModel.exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciseItem(exercise = exercise)
            }

            // Rodeta de càrrega al final de la llista mentre es descarrega la següent tanda
            if (viewModel.isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            // Si hi ha un error de xarxa, mostrem el missatge i el botó "Tornar a intentar" (punt 5)
            viewModel.error?.let { message ->
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = message,
                            color = MaterialTheme.colorScheme.error
                        )
                        Button(onClick = { viewModel.loadMore() }) {
                            Text("Tornar a intentar")
                        }
                    }
                }
            }
        }
    }
}