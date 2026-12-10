package org.insbaixcamp.fitnessapp.data

import android.content.Context
import android.content.SharedPreferences

// Gestor centralitzat per guardar i llegir dades persistents al dispositiu (SharedPreferences).
// Utilitza un constructor privat per aplicar el patró Singleton (una única instància a tota l'app).
class SharedPreferencesManager private constructor(context: Context) {

    // Fitxer intern privat on Android desa les parelles clau-valor de l'aplicació
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    companion object {
        // Nom del fitxer de preferències al sistema
        private const val PREFS_NAME = "fitness_app_prefs"

        // Variable volàtil que manté l'única instància compartida entre tots els fils d'execució
        @Volatile
        private var instance: SharedPreferencesManager? = null

        // Retorna l'instància única del gestor; si encara no existeix, la crea de forma segura (thread-safe)
        fun getInstance(context: Context): SharedPreferencesManager {
            return instance ?: synchronized(this) {
                instance ?: SharedPreferencesManager(context.applicationContext).also { instance = it }
            }
        }
    }

    // Llegeix un text (String) associat a una clau; si no existeix, retorna el valor per defecte
    fun getString(key: String, defaultValue: String = ""): String {
        return prefs.getString(key, defaultValue) ?: defaultValue
    }

    // Desa un text (String) de forma asíncrona (.apply)
    fun putString(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    // Llegeix un enter llarg (Long), útil per guardar dates en mil·lisegons
    fun getLong(key: String, defaultValue: Long = 0L): Long {
        return prefs.getLong(key, defaultValue)
    }

    // Desa un enter llarg (Long)
    fun putLong(key: String, value: Long) {
        prefs.edit().putLong(key, value).apply()
    }

    // Llegeix un nombre enter (Int), com per exemple l'alçada
    fun getInt(key: String, defaultValue: Int = 0): Int {
        return prefs.getInt(key, defaultValue)
    }

    // Desa un nombre enter (Int)
    fun putInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    // Llegeix un nombre decimal (Float), com per exemple el pes
    fun getFloat(key: String, defaultValue: Float = 0f): Float {
        return prefs.getFloat(key, defaultValue)
    }

    // Desa un nombre decimal (Float)
    fun putFloat(key: String, value: Float) {
        prefs.edit().putFloat(key, value).apply()
    }
}