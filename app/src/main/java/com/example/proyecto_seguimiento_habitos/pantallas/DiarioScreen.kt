package com.example.proyecto_seguimiento_habitos.pantallas

import com.example.proyecto_seguimiento_habitos.modelo.*
import com.example.proyecto_seguimiento_habitos.viewmodels.*
import com.example.proyecto_seguimiento_habitos.componentes.*

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Mi diario: todas las notas que el usuario dejó al cerrar cada día (la más nueva arriba).
// Tocar una nota permite cambiarla o borrarla (dejándola vacía).
@Composable
fun DiarioScreen(navController: NavController, habitosViewModel: HabitosViewModel) {
    val hoy = fechaDeHoy()
    // Días anteriores, del más nuevo al más viejo ("yyyy-MM-dd" se ordena bien como texto).
    // Hoy no va en la lista porque ya sale arriba.
    val fechas = habitosViewModel.notas.keys.filter { it != hoy }.sortedDescending()
    var fechaEditando by rememberSaveable { mutableStateOf<String?>(null) }

    ////////////////// Interfaz: diario
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ////////////////// Interfaz: encabezado
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                    Text("Mi diario", style = MaterialTheme.typography.headlineLarge)
                }
                Spacer(Modifier.height(8.dp))
                TarjetaNotaDelDia(
                    nota = habitosViewModel.notas[hoy],
                    onEscribir = { fechaEditando = hoy }
                )
                Spacer(Modifier.height(8.dp))
                Text("Días anteriores", style = MaterialTheme.typography.headlineMedium)
            }

            ////////////////// Interfaz: notas anteriores
            if (fechas.isEmpty()) {
                item {
                    Text(
                        "Aquí aparecerán las notas de los días anteriores.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            items(fechas, key = { it }) { fecha ->
                Surface(
                    onClick = { fechaEditando = fecha },
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = fechaLegible(fecha),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = habitosViewModel.notas[fecha] ?: "",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
            ////////////////////////
        }
    }
    ////////////////////////

    ////////////////// Interfaz: escribir / cambiar nota
    val fecha = fechaEditando
    if (fecha != null) {
        DialogoNota(
            titulo = if (fecha == hoy) "Nota de hoy" else fechaLegible(fecha),
            notaActual = habitosViewModel.notas[fecha] ?: "",
            onGuardar = { texto ->
                fechaEditando = null
                habitosViewModel.guardarNota(fecha, texto)
            },
            onCancelar = { fechaEditando = null }
        )
    }
    ////////////////////////
}

// "2026-10-27" -> "Martes, 27 de octubre de 2026"
private fun fechaLegible(fecha: String): String {
    val formato = DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", ESPANOL)
    return LocalDate.parse(fecha).format(formato).replaceFirstChar { it.uppercase() }
}
