# Estructura de pantalla, barras, diálogos y hojas (para copiar)

Copia el bloque y cambia solo lo que dice `// ← tuyo`. El estilo ya está puesto.

---

## Imports

```kotlin
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
```

---

## 1. Esqueleto de pantalla (Scaffold)

**Simple:**

```kotlin
Scaffold(
    containerColor = MaterialTheme.colorScheme.background
) { padding ->
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(horizontal = 24.dp)
    ) {
        // ← tus piezas aquí
    }
}
```

**Completo** (barra de arriba, barra de abajo y snackbar):

```kotlin
val snackbarHostState = remember { SnackbarHostState() }

Scaffold(
    snackbarHost = { SnackbarHost(snackbarHostState) },
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
        // ← pega aquí la barra de arriba (sección 2)
    },
    bottomBar = {
        BarraNavegacion(navController, rutaActual = "inicio")   // ← tu ruta
    }
) { padding ->
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding)
            .padding(horizontal = 24.dp)
    ) {
        // ← tus piezas aquí
    }
}
```

**Fondo de login y registro:** cambia `background` por `surface`.

---

## 2. Barra de arriba

### Volver + título centrado

```kotlin
topBar = {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "",   // ← tu título
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Spacer(Modifier.width(48.dp))   // hueco del mismo ancho que la flecha: centra el título
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    }
}
```

**Con X en vez de flecha:** cambia el ícono por `Icons.Outlined.Close` y `"Volver"` por `"Cerrar"`.

### Volver + título + botón a la derecha

Igual que la anterior, pero el `Spacer` del final se cambia por un botón:

```kotlin
topBar = {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Volver",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = "",   // ← tu título
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = { }) {   // ← tu acción
                Icon(
                    Icons.Outlined.MoreVert,   // ← tu ícono
                    contentDescription = "",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
    }
}
```

### Solo título grande (sin botones, como Perfil o Logros)

No va en `topBar`: va como primera pieza del contenido.

```kotlin
Text(
    text = "",   // ← tu título
    style = MaterialTheme.typography.headlineLarge
)
Text(
    text = "",   // ← tu subtítulo
    style = MaterialTheme.typography.bodySmall,
    color = MaterialTheme.colorScheme.onSurfaceVariant
)
Spacer(Modifier.height(20.dp))
```

---

## 3. Barra de abajo

**Con la pieza de la app** (ya navega sola):

```kotlin
bottomBar = {
    BarraNavegacion(navController, rutaActual = "inicio")   // ← "inicio", "calendario", "logros" o "perfil"
}
```

**A mano, con tus propias opciones.** Primero pega este molde al **final de tu archivo**
(fuera de tu pantalla):

```kotlin
@Composable
private fun OpcionBarra(icono: ImageVector, texto: String, activo: Boolean, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (activo) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        contentColor = if (activo) MaterialTheme.colorScheme.onPrimaryContainer
                       else MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        Column(
            modifier = Modifier.padding(horizontal = if (activo) 16.dp else 8.dp, vertical = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icono, contentDescription = null)
            Text(texto, style = MaterialTheme.typography.labelMedium)
        }
    }
}
```

Y en el `Scaffold`:

```kotlin
bottomBar = {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .sombraSuave(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp), 12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OpcionBarra(Icons.Outlined.Home, "", activo = true) { }      // ← texto y acción
            OpcionBarra(Icons.Outlined.Search, "", activo = false) { }   // ← texto y acción
            OpcionBarra(Icons.Outlined.Person, "", activo = false) { }   // ← texto y acción
        }
    }
}
```

---

## 4. Snackbar (aviso abajo que se va solo)

Son **3 piezas**. Las 2 primeras van arriba de tu `Scaffold`:

```kotlin
val snackbarHostState = remember { SnackbarHostState() }

LaunchedEffect(habitosViewModel.mensaje) {   // ← tu variable de mensaje
    val texto = habitosViewModel.mensaje     // ← la misma
    if (texto != null) {
        habitosViewModel.mensaje = null      // ← la misma
        snackbarHostState.showSnackbar(texto)
    }
}
```

La tercera va dentro del `Scaffold`:

```kotlin
snackbarHost = { SnackbarHost(snackbarHostState) },
```

---

## 5. Diálogo de confirmación (¿Seguro?)

Necesita una variable para abrirlo y cerrarlo:

```kotlin
var mostrarDialogo by rememberSaveable { mutableStateOf(false) }
```

Para abrirlo, desde un botón: `onClick = { mostrarDialogo = true }`.

```kotlin
if (mostrarDialogo) {
    AlertDialog(
        onDismissRequest = { mostrarDialogo = false },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        icon = {
            Icon(Icons.Outlined.DeleteOutline, contentDescription = null, tint = MaterialTheme.colorScheme.error)   // ← tu ícono
        },
        title = {
            Text("", style = MaterialTheme.typography.headlineMedium)   // ← tu pregunta
        },
        text = {
            Text("", style = MaterialTheme.typography.bodyMedium)       // ← tu explicación
        },
        confirmButton = {
            TextButton(onClick = {
                mostrarDialogo = false
                // ← tu acción
            }) {
                Text("", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.SemiBold)   // ← ej. "Eliminar"
            }
        },
        dismissButton = {
            TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") }
        }
    )
}
```

**Si no es para borrar:** quita el `color = ...error` del botón y cambia el ícono.

---

## 6. Diálogo de aviso (con círculo verde y un solo botón)

Usa la misma variable `mostrarDialogo` de arriba.

```kotlin
if (mostrarDialogo) {
    AlertDialog(
        onDismissRequest = { mostrarDialogo = false },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        icon = {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(64.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Outlined.EmojiEvents,   // ← tu ícono
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        },
        title = {
            Text("", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)   // ← tu título
        },
        text = {
            Text(
                "",   // ← tu mensaje
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(onClick = { mostrarDialogo = false }) { Text("") }   // ← ej. "Genial"
        }
    )
}
```

---

## 7. Diálogo con un campo de texto

Necesita su variable y la del texto:

```kotlin
var mostrarDialogo by rememberSaveable { mutableStateOf(false) }
var textoDialogo by rememberSaveable { mutableStateOf("") }
```

```kotlin
if (mostrarDialogo) {
    AlertDialog(
        onDismissRequest = { mostrarDialogo = false },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        title = {
            Text("", style = MaterialTheme.typography.headlineMedium)   // ← tu título
        },
        text = {
            CampoTexto(
                valor = textoDialogo,
                onValorChange = { textoDialogo = it },
                placeholder = "",               // ← tu texto de ayuda
                icono = Icons.Outlined.Person   // ← tu ícono
            )
        },
        confirmButton = {
            TextButton(onClick = {
                mostrarDialogo = false
                // ← tu acción con textoDialogo
            }) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") }
        }
    )
}
```

---

## 8. Reloj para elegir la hora

Pon `@OptIn(ExperimentalMaterial3Api::class)` encima del `@Composable` de tu pantalla.

```kotlin
var mostrarReloj by rememberSaveable { mutableStateOf(false) }
```

```kotlin
if (mostrarReloj) {
    val estado = rememberTimePickerState(initialHour = 7, initialMinute = 0, is24Hour = true)
    AlertDialog(
        onDismissRequest = { mostrarReloj = false },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        title = { Text("Elige la hora", style = MaterialTheme.typography.headlineMedium) },
        text = {
            TimePicker(
                state = estado,
                colors = TimePickerDefaults.colors(
                    clockDialColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    selectorColor = MaterialTheme.colorScheme.primary,
                    timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    timeSelectorSelectedContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        confirmButton = {
            TextButton(onClick = {
                val hora = "%02d:%02d".format(estado.hour, estado.minute)   // ej. "07:30"
                mostrarReloj = false
                // ← tu acción con hora
            }) { Text("Aceptar") }
        },
        dismissButton = {
            TextButton(onClick = { mostrarReloj = false }) { Text("Cancelar") }
        }
    )
}
```

---

## 9. Hoja de opciones que sube desde abajo

Pon `@OptIn(ExperimentalMaterial3Api::class)` encima del `@Composable` de tu pantalla.

```kotlin
var mostrarHoja by rememberSaveable { mutableStateOf(false) }
```

```kotlin
if (mostrarHoja) {
    ModalBottomSheet(
        onDismissRequest = { mostrarHoja = false },
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp)
        ) {
            Text("", style = MaterialTheme.typography.titleLarge)   // ← tu título
            Spacer(Modifier.height(16.dp))

            // ← pega aquí filas de opción (05-tarjetas-y-chips.md, sección 15)
        }
    }
}
```
