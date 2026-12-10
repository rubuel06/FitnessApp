package org.insbaixcamp.fitnessapp.ui.component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

// Component reutilitzable que mostra un menú desplegable (selector d'opcions) de Material 3
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuDesplegable(
    label: String,                         // Etiqueta del camp (ex: "Gènere" o "Objectiu")
    opcions: List<String>,                 // Llista d'opcions disponibles per escollir
    valorSeleccionat: String,              // Opció triada actualment que es mostra al camp
    onValorSeleccionat: (String) -> Unit,  // Callback que retorna la nova opció seleccionada al component pare
    modifier: Modifier = Modifier
) {
    // Controla si la llista d'opcions està desplegada (oberta) o plegada (tancada)
    var desplegat by remember {
        mutableStateOf(false)
    }

    // Contenidor de Material 3 que coordina el camp de text amb la finestra emergent d'opcions
    ExposedDropdownMenuBox(
        expanded = desplegat,
        onExpandedChange = { desplegat = it },
        modifier = modifier
    ) {

        // Camp de text de només lectura que mostra l'opció actual i la fletxa desplegable
        OutlinedTextField(
            value = valorSeleccionat,
            onValueChange = {},
            readOnly = true, // Evita que l'usuari escrigui text lliure; només pot triar de la llista
            label = { Text(label) },
            trailingIcon = {
                // Icona de fletxa que gira automàticament segons si el menú està obert o tancat
                ExposedDropdownMenuDefaults.TrailingIcon(
                    expanded = desplegat
                )
            },
            modifier = Modifier
                // Vincula aquest camp de text com a punt d'ancoratge on s'obrirà el menú
                .menuAnchor(
                    ExposedDropdownMenuAnchorType.PrimaryNotEditable
                )
                .fillMaxWidth()
        )

        // Llista flotant amb totes les opcions disponibles
        ExposedDropdownMenu(
            expanded = desplegat,
            // Tanca el menú si l'usuari toca fora de la llista o prem enrere
            onDismissRequest = {
                desplegat = false
            }
        ) {
            // Generem un element clicable per a cada opció de la llista
            opcions.forEach { opcio ->
                DropdownMenuItem(
                    text = { Text(opcio) },
                    onClick = {
                        onValorSeleccionat(opcio) // Notifica l'opció triada
                        desplegat = false         // Tanca el menú desplegable
                    }
                )
            }
        }
    }
}