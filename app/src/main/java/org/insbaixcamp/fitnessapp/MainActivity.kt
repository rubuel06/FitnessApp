package org.insbaixcamp.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.ui.screen.EditProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme
import org.insbaixcamp.fitnessappb.ui.screen.TrainingScreen // Recorda treure la 'b' si ja vas corregir el package de Tranining.kt

// Activitat principal i punt d'entrada de l'aplicació Android
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Permet que el contingut s'estengui per tota la pantalla (darrere la barra d'estat i navegació)
        enableEdgeToEdge()

        // Defineix la interfície d'usuari mitjançant Jetpack Compose
        setContent {
            FitnessAppTheme {
                // Contenidor base que respecta els marges del sistema (innerPadding)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // Pantalla actual que es mostra en obrir l'aplicació
                        TrainingScreen()
                    }
                }
            }
        }
    }
}

// Composable que gestiona l'estat del perfil i alterna entre visualitzar-lo o editar-lo
@Composable
fun FitnessApp() {
    // Estats en memòria amb les dades inicials de l'usuari
    var nom: String by remember { mutableStateOf("Laia") }
    var email: String by remember { mutableStateOf("laia.soler@exemple.com") }
    var dataNaixement: String by remember { mutableStateOf("14/05/1999") }
    var genere: String by remember { mutableStateOf("Dona") }
    // Controla quina pantalla es mostra: false = vista de perfil, true = formulari d'edició
    var editant: Boolean by remember { mutableStateOf(false) }
    var pes: Double by remember { mutableStateOf(60.0) }
    var alçada: Double by remember { mutableStateOf(165.0) }
    var objectius: String by remember { mutableStateOf("Guanyar massa muscular") }

    // Navegació condicional segons si l'usuari està editant o no el seu perfil
    if (editant) {
        EditProfileScreen(
            nom,
            email,
            dataNaixement,
            genere,
            onGuardar = { editant = false }, // Torna a la vista de perfil en guardar
            pes,
            alçada,
            objectius,
        )
    } else {
        ProfileScreen(
            nom,
            email,
            dataNaixement,
            genere,
            onEditar = { editant = true }, // Obre el formulari d'edició
            pes,
            alçada,
            objectius
        )
    }
}

// Previsualització del flux de perfil a l'editor d'Android Studio
@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    FitnessAppTheme {
        FitnessApp()
    }
}