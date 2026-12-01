package com.example.proyecto_seguimiento_habitos.pantallas

import com.example.proyecto_seguimiento_habitos.modelo.*
import com.example.proyecto_seguimiento_habitos.viewmodels.*
import com.example.proyecto_seguimiento_habitos.componentes.*

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DragHandle
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.KeyboardArrowUp
import androidx.compose.material.icons.outlined.Save
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController

// Alto de cada fila + espacio entre filas (sirve para saber cuándo una fila pasa por encima de otra)
private val ALTO_FILA = 72.dp
private val ESPACIO_FILAS = 8.dp

// Ordenar hábitos: mantener presionado un hábito y arrastrarlo arriba o abajo.
// También se puede mover con las flechas. Al guardar, el orden queda en Firestore
// y se ve igual en el inicio aunque se cierre la app.
@Composable
fun OrdenarHabitosScreen(navController: NavController, habitosViewModel: HabitosViewModel) {
    // Copia de la lista para ir moviendo (no se guarda hasta tocar "Guardar")
    var lista by remember { mutableStateOf(habitosViewModel.activos()) }
    var idArrastrando by remember { mutableStateOf<String?>(null) }   // hábito que se está arrastrando
    var desplazamiento by remember { mutableFloatStateOf(0f) }         // cuánto se movió el dedo (px)

    // Distancia en píxeles entre una fila y la siguiente
    val paso = with(LocalDensity.current) { (ALTO_FILA + ESPACIO_FILAS).toPx() }

    // Mueve un hábito de una posición a otra (si la posición nueva existe)
    fun moverHabito(desde: Int, hasta: Int) {
        if (hasta < 0 || hasta > lista.lastIndex) return
        lista = mover(lista, desde, hasta)
    }

    ////////////////// Interfaz: ordenar hábitos
    Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp)
        ) {
            ////////////////// Interfaz: encabezado
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                }
                Text("Ordenar hábitos", style = MaterialTheme.typography.headlineLarge)
            }
            Text(
                "Mantén presionado un hábito y arrástralo. Los de arriba aparecerán primero en tu día.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(20.dp))

            if (lista.isEmpty()) {
                Text(
                    "Todavía no tienes hábitos para ordenar.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            ////////////////// Interfaz: lista que se puede arrastrar
            Column(verticalArrangement = Arrangement.spacedBy(ESPACIO_FILAS)) {
                lista.forEachIndexed { posicion, habito ->
                    // key: así Compose sabe qué fila es cuál aunque cambien de lugar
                    key(habito.id) {
                        val arrastrando = idArrastrando == habito.id
                        FilaOrdenar(
                            habito = habito,
                            arrastrando = arrastrando,
                            puedeSubir = posicion > 0,
                            puedeBajar = posicion < lista.lastIndex,
                            onSubir = { moverHabito(posicion, posicion - 1) },
                            onBajar = { moverHabito(posicion, posicion + 1) },
                            modifier = Modifier
                                .zIndex(if (arrastrando) 1f else 0f)              // la que se arrastra va encima
                                .graphicsLayer { translationY = if (arrastrando) desplazamiento else 0f }
                                .pointerInput(habito.id) {
                                    detectDragGesturesAfterLongPress(
                                        onDragStart = {
                                            idArrastrando = habito.id
                                            desplazamiento = 0f
                                        },
                                        onDrag = { cambio, arrastre ->
                                            cambio.consume()
                                            desplazamiento += arrastre.y
                                            val actual = lista.indexOfFirst { it.id == habito.id }
                                            // Pasó la mitad de la fila de abajo: cambian de lugar
                                            if (desplazamiento > paso / 2 && actual < lista.lastIndex) {
                                                moverHabito(actual, actual + 1)
                                                desplazamiento -= paso
                                            }
                                            // Pasó la mitad de la fila de arriba: cambian de lugar
                                            if (desplazamiento < -paso / 2 && actual > 0) {
                                                moverHabito(actual, actual - 1)
                                                desplazamiento += paso
                                            }
                                        },
                                        onDragEnd = {
                                            idArrastrando = null
                                            desplazamiento = 0f
                                        },
                                        onDragCancel = {
                                            idArrastrando = null
                                            desplazamiento = 0f
                                        }
                                    )
                                }
                        )
                    }
                }
            }
            ////////////////////////
            Spacer(Modifier.height(24.dp))

            ////////////////// Interfaz: guardar
            BotonPrincipal(
                texto = "Guardar orden",
                onClick = {
                    habitosViewModel.guardarOrden(lista)
                    navController.popBackStack()
                },
                habilitado = lista.isNotEmpty(),
                iconoInicio = Icons.Outlined.Save,
                iconoFinal = null
            )
        }
    }
    ////////////////////////
}

// Fila de un hábito con el asa para arrastrar y las flechas para subir/bajar
@Composable
private fun FilaOrdenar(
    habito: Habito,
    arrastrando: Boolean,
    puedeSubir: Boolean,
    puedeBajar: Boolean,
    onSubir: () -> Unit,
    onBajar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colores = MaterialTheme.colorScheme
    val forma = RoundedCornerShape(20.dp)
    ////////////////// Interfaz: fila para ordenar
    Surface(
        shape = forma,
        color = if (arrastrando) colores.primaryContainer else colores.surfaceContainerLowest,
        border = BorderStroke(1.dp, colores.surfaceVariant),
        shadowElevation = if (arrastrando) 8.dp else 0.dp,
        modifier = modifier
            .fillMaxWidth()
            .height(ALTO_FILA)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Filled.DragHandle,
                contentDescription = null,
                tint = if (arrastrando) colores.onPrimaryContainer else colores.onSurfaceVariant
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = habito.nombre,
                style = MaterialTheme.typography.titleMedium,
                color = if (arrastrando) colores.onPrimaryContainer else colores.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onSubir, enabled = puedeSubir) {
                Icon(Icons.Outlined.KeyboardArrowUp, contentDescription = "Subir ${habito.nombre}")
            }
            IconButton(onClick = onBajar, enabled = puedeBajar) {
                Icon(Icons.Outlined.KeyboardArrowDown, contentDescription = "Bajar ${habito.nombre}")
            }
        }
    }
    ////////////////////////
}
