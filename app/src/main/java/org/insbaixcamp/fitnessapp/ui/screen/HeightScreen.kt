package org.insbaixcamp.fitnessapp.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.insbaixcamp.fitnessapp.tool.CalculadoraIMC
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

// Pantalla de seguiment de pes i càlcul de l'Índex de Massa Corporal (IMC)
@Composable
fun HeightScreen(pes: Double, pesObjectiu: Double, alçada: Int) {
    // Llista en memòria per anar emmagatzemant els pesos registrats durant la sessió
    val listPes = remember { mutableListOf<Double>() }
    // Últim pes confirmat en prémer el botó "Guardar pes"
    var pesNou: Double by remember { mutableStateOf(pes) }
    // Valor temporal del camp de text mentre l'usuari escriu
    var _pes: Double by remember { mutableStateOf(pes) }

    Column(Modifier.fillMaxHeight()) {

        // --- FILA SUPERIOR: 3 TARGETES INFORMATIVES ---
        Row(
            Modifier
                .fillMaxWidth()
                .padding(4.dp)
                .wrapContentHeight()
        ) {
            // Targeta 1: Mostra el pes actual de l'usuari
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .wrapContentHeight()
                ) {
                    Text("Pes actual")
                    Text("$pes Kg", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Targeta 2: Mostra el pes objectiu que vol assolir
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(8.dp)
                        .wrapContentHeight()
                ) {
                    Text("Pes objectiu")
                    Text("$pesObjectiu Kg", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Targeta 3: Calcula i mostra l'IMC mitjançant la classe utilitària CalculadoraIMC
            Card(
                Modifier
                    .padding(4.dp)
                    .weight(1f)
            ) {
                Column(
                    modifier = Modifier
                        .padding(4.dp)
                        .wrapContentHeight()
                ) {
                    Text("IMC")
                    val imc = CalculadoraIMC.calcularIMC(pes, alçada)
                    Text("$imc ", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // --- SECCIÓ: REGISTRE D'UN NOU PES ---
        Text(
            text = "Registrar un nou pes",
            Modifier.padding(top = 16.dp)
        )

        // Camp de text per introduir el nou pes; converteix l'entrada a Double de forma segura
        OutlinedTextField(
            label = { Text(text = "Nou pes kg") },
            onValueChange = { _pes = it.toDoubleOrNull() ?: _pes },
            value = _pes.toString(),
            modifier = Modifier
                .padding(8.dp)
                .fillMaxWidth()
        )

        // Botó que confirma el valor introduït i l'afegeix a l'historial de la sessió
        Button(
            onClick = {
                pesNou = _pes
                listPes.add(pesNou)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(text = "Guardar pes")
        }

        // --- SECCIÓ: GRÀFICA D'EVOLUCIÓ ---
        Text(
            text = "Evolució del pes",
            Modifier.padding(top = 16.dp, start = 8.dp)
        )

        // Contenidor reservat per dibuixar el gràfic d'evolució del pes
        Card(modifier = Modifier.padding(8.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            )
        }

        // --- SECCIÓ: LLISTA DE REGISTRES ANTERIORS ---
        Text(
            text = "Ultims registres",
            Modifier.padding(top = 16.dp, start = 8.dp)
        )
    }
}

// Previsualització de la pantalla a l'editor d'Android Studio amb valors de prova
@Preview(showBackground = true)
@Composable
fun TrackingScreenPreview() {
    FitnessAppTheme {
        HeightScreen(70.0, 60.0, 170)
    }
}