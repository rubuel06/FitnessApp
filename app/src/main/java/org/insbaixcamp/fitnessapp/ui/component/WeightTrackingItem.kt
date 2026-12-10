package org.insbaixcamp.fitnessapp.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.insbaixcamp.fitnessapp.data.WeightTracking
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

// Component visual que dibuixa una fila individual dins de la llista de seguiment de pes
@Composable
fun WeightTrackingItem(item: WeightTracking) {
    // Disposició horitzontal amb tots els elements alineats verticalment al centre
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icona de calendari a l'esquerra
        Icon(
            imageVector = Icons.Default.DateRange,
            contentDescription = "Calendari",
            modifier = Modifier.padding(horizontal = 4.dp)
        )

        // Data del registre formatada a "dd/MM/yyyy" (ocupa la meitat de l'espai restant)
        Text(
            text = formatDate(item.data),
            modifier = Modifier.weight(1f)
        )

        // Valor del pes enregistrat en quilograms (ocupa l'altra meitat de l'espai)
        Text(
            text = "${item.pes} Kg",
            modifier = Modifier.weight(1f)
        )
    }
}

// Previsualització del component a l'editor d'Android Studio sense necessitat d'executar l'app
@Preview(showBackground = true)
@Composable
fun WeightTrackingItemPreview() {
    val data = System.currentTimeMillis()
    val pes = 70.0
    val item = WeightTracking(pes, data)

    FitnessAppTheme {
        WeightTrackingItem(item)
    }
}