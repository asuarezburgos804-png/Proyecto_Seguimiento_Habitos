package com.example.proyecto_seguimiento_habitos.pantallas

import com.example.proyecto_seguimiento_habitos.viewmodels.*
import com.example.proyecto_seguimiento_habitos.ui.theme.Acento
import com.example.proyecto_seguimiento_habitos.ui.theme.Acentos
import com.example.proyecto_seguimiento_habitos.ui.theme.LocalTemaOscuro
import com.example.proyecto_seguimiento_habitos.ui.theme.Temas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

// Tema y colores: el usuario elige modo claro/oscuro y el color principal de la app.
// Los cambios se ven al instante y quedan guardados en el teléfono.
@Composable
fun AjustesScreen(navController: NavController, ajustesViewModel: AjustesViewModel) {
    ////////////////// Interfaz: ajustes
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
                Text("Tema y colores", style = MaterialTheme.typography.headlineLarge)
            }
            Spacer(Modifier.height(24.dp))

            ////////////////// Interfaz: tema
            Text("Tema", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    OpcionTema(Icons.Outlined.PhoneAndroid, "Igual que el teléfono", Temas.SISTEMA, ajustesViewModel)
                    OpcionTema(Icons.Outlined.LightMode, "Claro", Temas.CLARO, ajustesViewModel)
                    OpcionTema(Icons.Outlined.DarkMode, "Oscuro", Temas.OSCURO, ajustesViewModel)
                }
            }
            Spacer(Modifier.height(24.dp))

            ////////////////// Interfaz: color principal
            Text("Color principal", style = MaterialTheme.typography.headlineMedium)
            Text(
                "Cambia el color de los botones, tarjetas y barra inferior.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(12.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                for (acento in Acentos.LISTA) {
                    OpcionAcento(
                        acento = acento,
                        elegido = ajustesViewModel.acento == acento.id,
                        onElegir = { ajustesViewModel.cambiarAcento(acento.id) }
                    )
                }
            }
            Spacer(Modifier.height(24.dp))

            Text(
                "Tu foto de perfil y tu nombre se cambian desde Perfil, con el lápiz junto a tu nombre.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
    ////////////////////////
}

// Fila de una opción de tema (con su botón redondo)
@Composable
private fun OpcionTema(icono: ImageVector, texto: String, valor: String, ajustesViewModel: AjustesViewModel) {
    val elegido = ajustesViewModel.tema == valor
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .selectable(
                selected = elegido,
                role = Role.RadioButton,
                onClick = { ajustesViewModel.cambiarTema(valor) }
            )
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icono, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.width(16.dp))
        Text(texto, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        RadioButton(selected = elegido, onClick = null)
    }
}

// Fila de un color principal: círculo con el color y su nombre
@Composable
private fun OpcionAcento(acento: Acento, elegido: Boolean, onElegir: () -> Unit) {
    val colores = MaterialTheme.colorScheme
    // En modo oscuro se muestra la versión clara del color (la que se usa en ese modo)
    val muestra = if (LocalTemaOscuro.current) acento.oscuroPrimary else acento.claroPrimary
    val check = if (LocalTemaOscuro.current) acento.oscuroOnPrimary else colores.onPrimary

    Surface(
        onClick = onElegir,
        shape = RoundedCornerShape(16.dp),
        color = colores.surfaceContainerLowest,
        border = BorderStroke(if (elegido) 2.dp else 1.dp, if (elegido) muestra else colores.surfaceVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(shape = CircleShape, color = muestra, modifier = Modifier.size(36.dp)) {
                if (elegido) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.Check, contentDescription = null, tint = check, modifier = Modifier.size(20.dp))
                    }
                }
            }
            Spacer(Modifier.width(16.dp))
            Text(acento.nombre, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
