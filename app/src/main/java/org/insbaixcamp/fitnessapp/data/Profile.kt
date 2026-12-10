package org.insbaixcamp.fitnessapp.data

import android.content.Context

// Classe model que representa les dades del perfil de l'usuari
class Profile {
    // Atribut privat per guardar el nom internament (es gestiona mitjançant getNom i setNom)
    private var nom: String = ""

    // Dades personals i físiques de l'usuari
    var email: String = ""
    var dataNaixement: Long = 0     // Data guardada en format mil·lisegons (Timestamp)
    var genere: String = ""
    var pes: Double = 0.0           // Pes actual en kg
    var pesObjectiu: Double = 0.0   // Pes que l'usuari vol assolir en kg
    var alçada: Int = 0             // Alçada en centímetres
    var objectiu: String = ""       // Meta principal (ex: perdre pes, guanyar massa muscular...)

    // Recupera el nom desat permanentment a les SharedPreferences del dispositiu
    fun getNom(context: Context): String {
        nom = SharedPreferencesManager.getInstance(context).getString("nom", "")
        return nom
    }

    // Actualitza el nom a memòria i el desa permanentment a les SharedPreferences
    fun setNom(context: Context, nomNou: String) {
        nom = nomNou
        SharedPreferencesManager.getInstance(context).putString("nom", nomNou)
    }
}