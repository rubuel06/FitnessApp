package org.insbaixcamp.fitnessapp.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import org.insbaixcamp.fitnessapp.R
import org.insbaixcamp.fitnessapp.data.Exercise

// Component visual reutilitzable que dibuixa la targeta individual de cada exercici a la llista
@Composable
fun ExerciseItem(exercise: Exercise) {

    // Contenidor amb cantonades arrodonides i elevació de Material 3
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        // Disposició horitzontal: imatge a l'esquerra i textos a la dreta
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Càrrega asíncrona de la imatge/GIF de l'exercici des d'Internet mitjançant Coil
            AsyncImage(
                model = exercise.gifUrl,
                contentDescription = exercise.name,
                // Icona per defecte mentre es descarrega, si falla la xarxa o si la URL és nul·la
                placeholder = painterResource(id = R.drawable.baseline_fitness_center_24),
                error = painterResource(id = R.drawable.baseline_fitness_center_24),
                fallback = painterResource(id = R.drawable.baseline_fitness_center_24),
                modifier = Modifier.size(96.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.width(12.dp))

            // Columna amb tota la informació textual, ocupant la resta d'espai disponible (weight 1f)
            Column(
                modifier = Modifier.weight(1f)
            ) {
                // Nom principal de l'exercici en negreta
                Text(
                    text = exercise.name,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(4.dp))

                // Llista de parts del cos implicades separades per comes
                Text(
                    text = exercise.bodyParts.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall
                )

                // Llista de músculs principals treballats separats per comes
                Text(
                    text = exercise.targetMuscles.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}