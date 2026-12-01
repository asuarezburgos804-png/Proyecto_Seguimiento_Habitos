package com.example.proyecto_seguimiento_habitos.viewmodels

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.edit
import androidx.lifecycle.AndroidViewModel
import com.example.proyecto_seguimiento_habitos.ui.theme.Acentos
import com.example.proyecto_seguimiento_habitos.ui.theme.Temas

// Personalización de la app: tema (claro / oscuro / del sistema) y color principal.
// Se guarda en el teléfono (SharedPreferences), así se aplica desde que se abre la app,
// incluso en la pantalla de login.
class AjustesViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("ajustes", Context.MODE_PRIVATE)

    var tema by mutableStateOf(prefs.getString("tema", Temas.SISTEMA) ?: Temas.SISTEMA)
    var acento by mutableStateOf(prefs.getString("acento", Acentos.VERDE.id) ?: Acentos.VERDE.id)

    // Cambia el tema y lo guarda
    fun cambiarTema(nuevo: String) {
        tema = nuevo
        prefs.edit { putString("tema", nuevo) }
    }

    // Cambia el color principal y lo guarda
    fun cambiarAcento(nuevo: String) {
        acento = nuevo
        prefs.edit { putString("acento", nuevo) }
    }
}
