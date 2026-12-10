package org.insbaixcamp.fitnessapp.ui.component

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

// Component reutilitzable que mostra un camp de text amb icona de calendari
// i obre un selector visual de dates (DatePickerDialog) en prémer-hi
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendariPicker(
    label: String,                       // Etiqueta que es mostra al camp (ex: "Data de naixement")
    selectedDateMillis: Long?,           // Data seleccionada actualment en mil·lisegons (o null si no n'hi ha)
    onDateSelected: (Long) -> Unit,      // Funció callback que retorna la nova data triada en mil·lisegons
    modifier: Modifier = Modifier
) {
    // Controla si la finestra emergent del calendari està oberta o tancada
    var showDatePicker by remember { mutableStateOf(false) }

    // Converteix els mil·lisegons a text llegible ("dd/MM/yyyy"); si és null, deixa el text buit
    val formattedDate = selectedDateMillis?.let { formatDate(it) } ?: ""

    // Camp de text de només lectura: l'usuari no pot escriure-hi a mà, només triar des del calendari
    OutlinedTextField(
        value = formattedDate,
        onValueChange = {},
        readOnly = true,
        label = { Text(label) },
        placeholder = { Text("dd/MM/aaaa") },
        trailingIcon = {
            // Botó amb la icona del calendari a la dreta del camp de text
            IconButton(
                onClick = { showDatePicker = true }
            ) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Seleccionar data"
                )
            }
        },
        modifier = modifier
    )

    // Finestra emergent (modal) amb el selector de calendari de Material 3
    if (showDatePicker) {

        // Estat intern del calendari, inicialitzat amb la data que ja tenia l'usuari (si n'hi havia)
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = selectedDateMillis
        )

        DatePickerDialog(
            // Tanca el diàleg si l'usuari toca fora de la finestra o prem enrere
            onDismissRequest = {
                showDatePicker = false
            },
            confirmButton = {
                TextButton(
                    // Només permet confirmar si s'ha marcat alguna data al calendari
                    enabled = datePickerState.selectedDateMillis != null,
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            onDateSelected(it)       // Envia la data triada al component pare
                            showDatePicker = false   // Tanca el calendari
                        }
                    }
                ) {
                    Text("Acceptar")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Cancel·lar")
                }
            }
        ) {
            // Component visual del calendari mensual dins del diàleg
            DatePicker(
                state = datePickerState
            )
        }
    }
}

// Converteix una data en mil·lisegons (Long) a un text amb format "dd/MM/yyyy"
fun formatDate(millis: Long): String {
    val formatter = SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    )
    // Forcem la zona horària UTC perquè Material DatePicker treballa en UTC i evitar desfasaments d'un dia
    formatter.timeZone = TimeZone.getTimeZone("UTC")

    return formatter.format(Date(millis))
}

// Converteix un text amb format "dd/MM/yyyy" a mil·lisegons (Long); retorna null si el format és incorrecte
fun parseDateToMillis(dateStr: String): Long? {
    return try {
        val formatter = SimpleDateFormat(
            "dd/MM/yyyy",
            Locale.getDefault()
        )
        formatter.timeZone = TimeZone.getTimeZone("UTC")
        formatter.parse(dateStr)?.time
    } catch (e: Exception) {
        null
    }
}