package com.example.proyecto_seguimiento_habitos.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.FormatQuote
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp

// Máximo de letras de una nota del diario (es un comentario breve)
const val MAX_LETRAS_NOTA = 200

// Tarjeta con la frase motivacional del día
@Composable
fun TarjetaFrase(frase: String) {
    val colores = MaterialTheme.colorScheme
    ////////////////// Interfaz: frase del día
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = colores.secondaryContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.FormatQuote,
                contentDescription = null,
                tint = colores.primary,
                modifier = Modifier.size(28.dp)
            )
            Spacer(Modifier.width(12.dp))
            Text(
                text = frase,
                style = MaterialTheme.typography.bodyMedium,
                fontStyle = FontStyle.Italic,
                color = colores.onSecondaryContainer
            )
        }
    }
    ////////////////////////
}

// Tarjeta del diario de hoy: muestra la nota o invita a escribirla
@Composable
fun TarjetaNotaDelDia(nota: String?, onEscribir: () -> Unit) {
    val colores = MaterialTheme.colorScheme
    ////////////////// Interfaz: nota del día
    Surface(
        onClick = onEscribir,
        shape = RoundedCornerShape(20.dp),
        color = colores.surfaceContainerLowest,
        modifier = Modifier
            .fillMaxWidth()
            .sombraSuave(RoundedCornerShape(20.dp))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Outlined.EditNote, contentDescription = null, tint = colores.primary)
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Nota del día", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = if (nota.isNullOrBlank()) "¿Cómo te fue hoy? Toca para escribir por qué cumpliste o fallaste."
                    else nota,
                    style = MaterialTheme.typography.bodySmall,
                    color = colores.onSurfaceVariant
                )
            }
        }
    }
    ////////////////////////
}

// Ventana para escribir o cambiar la nota de un día
@Composable
fun DialogoNota(
    titulo: String,
    notaActual: String,
    onGuardar: (String) -> Unit,
    onCancelar: () -> Unit
) {
    var texto by rememberSaveable { mutableStateOf(notaActual) }

    ////////////////// Interfaz: escribir nota
    AlertDialog(
        onDismissRequest = onCancelar,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        title = { Text(titulo, style = MaterialTheme.typography.headlineMedium) },
        text = {
            Column {
                Text(
                    "Deja un comentario breve sobre tu día: qué te ayudó o qué te lo impidió.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = texto,
                    // No deja pasar del máximo de letras
                    onValueChange = { if (it.length <= MAX_LETRAS_NOTA) texto = it },
                    placeholder = { Text("Ej. Hoy dormí poco y no fui a correr.") },
                    supportingText = { Text("${texto.length}/$MAX_LETRAS_NOTA") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 120.dp)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onGuardar(texto) }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onCancelar) { Text("Cancelar") }
        }
    )
    ////////////////////////
}
