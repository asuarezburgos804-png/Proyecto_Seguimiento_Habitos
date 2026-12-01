# Tarjetas, chips, íconos y avisos (para copiar)

Copia el bloque y cambia solo lo que dice `// ← tuyo`. El fondo, las esquinas, los bordes
y la sombra ya tienen el estilo de la app.

Casi todo aquí es la misma idea:

```
Surface   ← fondo, forma, borde, sombra
 └─ Row / Column / Box   ← cómo se ordena lo de adentro
```

---

## Imports

```kotlin
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
import com.example.proyecto_seguimiento_habitos.modelo.*
```

---

## Tarjetas

### 1. Tarjeta blanca

```kotlin
Surface(
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    modifier = Modifier
        .fillMaxWidth()
        .sombraSuave(RoundedCornerShape(24.dp))
) {
    Column(modifier = Modifier.padding(16.dp)) {
        // ← tus piezas aquí
    }
}
```

### 2. Tarjeta que se puede tocar

```kotlin
Surface(
    onClick = { },   // ← tu acción
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    modifier = Modifier
        .fillMaxWidth()
        .sombraSuave(RoundedCornerShape(24.dp))
) {
    Column(modifier = Modifier.padding(16.dp)) {
        // ← tus piezas aquí
    }
}
```

### 3. Tarjeta con ícono, título y detalle (como la de un hábito)

```
┌──────────────────────────────────┐
│ [♡]  Título                    › │
│      Detalle en gris             │
└──────────────────────────────────┘
```

```kotlin
Surface(
    onClick = { },   // ← tu acción
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    modifier = Modifier
        .fillMaxWidth()
        .sombraSuave(RoundedCornerShape(24.dp))
) {
    Row(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Cuadrado con ícono
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
            modifier = Modifier.size(48.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.Spa, contentDescription = null, tint = MaterialTheme.colorScheme.primary)   // ← tu ícono
            }
        }
        Spacer(Modifier.width(16.dp))

        // Título y detalle
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "",   // ← tu título
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "",   // ← tu detalle
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Flecha al final (bórrala si no la quieres)
        Icon(
            Icons.Filled.ChevronRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
```

### 4. Tarjeta apagada (completada o archivada)

Igual que la blanca, pero gris, con borde y sin sombra.

```kotlin
Surface(
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
    modifier = Modifier.fillMaxWidth()
) {
    Column(modifier = Modifier.padding(16.dp)) {
        // ← tus piezas aquí (usa textos en onSurfaceVariant)
    }
}
```

### 5. Tarjeta verde (resumen grande)

```
┌──────────────────────────────────┐
│ Etiqueta pequeña            60%  │
│ Texto grande                     │
│ ▓▓▓▓▓▓▓▓▓▓▓▓░░░░░░░░             │
│ Texto de abajo                   │
└──────────────────────────────────┘
```

```kotlin
Surface(
    shape = RoundedCornerShape(24.dp),
    color = MaterialTheme.colorScheme.primary,
    modifier = Modifier
        .fillMaxWidth()
        .sombraSuave(RoundedCornerShape(24.dp))
) {
    Column(modifier = Modifier.padding(20.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "",   // ← etiqueta pequeña, ej. "Tu día de hoy"
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.75f)
                )
                Text(
                    text = "",   // ← texto grande, ej. "3 de 5 hábitos"
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Text(
                text = "",   // ← número a la derecha, ej. "60%"
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
        Spacer(Modifier.height(16.dp))
        BarraProgreso(
            avance = 0.6f,   // ← de 0f a 1f
            colorRiel = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.25f),
            colorAvance = MaterialTheme.colorScheme.onPrimary
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "",   // ← texto de abajo
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
        )
    }
}
```

### 6. Tarjeta de un dato (ícono, número y texto)

**Con la pieza de la app:**

```kotlin
TarjetaEstadistica(
    icono = Icons.Outlined.Percent,   // ← tu ícono
    valor = "",                       // ← ej. "80%"
    titulo = ""                       // ← ej. "Cumplimiento"
)
```

**Tres en fila, del mismo ancho:**

```kotlin
Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
    TarjetaEstadistica(Icons.Outlined.Percent, "", "", Modifier.weight(1f))       // ← valor, título
    TarjetaEstadistica(Icons.Outlined.EmojiEvents, "", "", Modifier.weight(1f))   // ← valor, título
    TarjetaEstadistica(Icons.Outlined.TaskAlt, "", "", Modifier.weight(1f))       // ← valor, título
}
```

**A mano:**

```kotlin
Surface(
    shape = RoundedCornerShape(20.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
    modifier = Modifier.sombraSuave(RoundedCornerShape(20.dp), 2.dp)
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            Icons.Outlined.Percent,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiaryContainer,
            modifier = Modifier.size(18.dp)
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = "",   // ← tu número
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = "",   // ← tu texto
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
```

---

## Íconos con fondo

### 7. Cuadrado suave con ícono

```kotlin
Surface(
    shape = RoundedCornerShape(8.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant),
    modifier = Modifier.size(48.dp)
) {
    Box(contentAlignment = Alignment.Center) {
        Icon(
            Icons.Outlined.Spa,   // ← tu ícono (o iconoCategoria("Salud"))
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}
```

### 8. Círculo con ícono

```kotlin
Surface(
    shape = CircleShape,
    color = MaterialTheme.colorScheme.primaryContainer,
    modifier = Modifier.size(52.dp)
) {
    Box(contentAlignment = Alignment.Center) {
        Icon(
            Icons.Outlined.EmojiEvents,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
```

### 9. Círculo con letra (como el avatar sin foto)

```kotlin
Surface(
    shape = CircleShape,
    color = MaterialTheme.colorScheme.primaryContainer,
    modifier = Modifier.size(72.dp)
) {
    Box(contentAlignment = Alignment.Center) {
        Text(
            text = "",   // ← tu letra, ej. "A"
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
```

**Foto de perfil con la pieza de la app** (si no hay foto, sale la letra):

```kotlin
AvatarUsuario(
    avatar = "",    // ← la foto guardada (o "" si no hay)
    inicial = "",   // ← ej. "A"
    tamano = 72.dp
)
```

---

## Chips y píldoras

### 10. Píldora seleccionable (categorías, días)

```kotlin
val elegida = false   // ← tu variable o condición

Surface(
    onClick = { },    // ← tu acción
    shape = RoundedCornerShape(50),
    color = if (elegida) MaterialTheme.colorScheme.primaryContainer
            else MaterialTheme.colorScheme.surfaceContainerLowest,
    contentColor = if (elegida) MaterialTheme.colorScheme.onPrimaryContainer
                   else MaterialTheme.colorScheme.onSurfaceVariant,
    border = BorderStroke(
        1.dp,
        if (elegida) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
    )
) {
    Text(
        text = "",   // ← tu texto
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
    )
}
```

### 11. Chip con ícono (como el de racha o nivel)

**Naranja (racha):**

```kotlin
Surface(
    shape = RoundedCornerShape(50),
    color = Color(0xFFFFDCC5),
    border = BorderStroke(1.dp, Color(0xFFF3E0D2)),
    modifier = Modifier.sombraSuave(RoundedCornerShape(50), 1.dp)
) {
    Row(
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.LocalFireDepartment,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiaryContainer,
            modifier = Modifier.size(17.dp)
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = "",   // ← tu texto, ej. "3"
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.tertiary
        )
    }
}
```

**Verde (nivel):**

```kotlin
Surface(
    shape = RoundedCornerShape(50),
    color = MaterialTheme.colorScheme.primaryContainer,
    modifier = Modifier.sombraSuave(RoundedCornerShape(50), 1.dp)
) {
    Row(
        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.Star,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.size(17.dp)
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = "",   // ← tu texto, ej. "Nv. 2"
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
```

### 12. Título con contador al lado (ej. "Pendientes hoy (2)")

```kotlin
Row(verticalAlignment = Alignment.CenterVertically) {
    Text(
        text = "",   // ← tu título
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onBackground
    )
    Spacer(Modifier.width(8.dp))
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Text(
            text = "",   // ← tu número
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
        )
    }
}
```

---

## Avisos y filas

### 13. Aviso rojo

```kotlin
Surface(
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.errorContainer,
    modifier = Modifier.fillMaxWidth()
) {
    Row(
        modifier = Modifier.padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Outlined.LockClock,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onErrorContainer
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = "",   // ← tu mensaje
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onErrorContainer
        )
    }
}
```

**Verde** (cambia los 3 colores):

```kotlin
color = MaterialTheme.colorScheme.primaryContainer          // en el Surface
tint = MaterialTheme.colorScheme.onPrimaryContainer         // en el Icon
color = MaterialTheme.colorScheme.onPrimaryContainer        // en el Text
```

### 14. Mensaje de "vacío" (cuando no hay nada que mostrar)

```kotlin
Column(
    modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 48.dp),
    horizontalAlignment = Alignment.CenterHorizontally
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        modifier = Modifier.size(72.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                Icons.Outlined.Spa,   // ← tu ícono
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
        }
    }
    Spacer(Modifier.height(16.dp))
    Text(
        text = "",   // ← tu título, ej. "Aún no tienes hábitos"
        style = MaterialTheme.typography.headlineMedium,
        textAlign = TextAlign.Center
    )
    Spacer(Modifier.height(8.dp))
    Text(
        text = "",   // ← tu explicación
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
}
```

### 15. Fila de opción que se puede tocar (ícono + título + detalle)

```kotlin
Surface(
    onClick = { },   // ← tu acción
    shape = RoundedCornerShape(12.dp),
    color = Color.Transparent,
    modifier = Modifier.fillMaxWidth()
) {
    Row(
        modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Outlined.Edit,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.width(16.dp))
        Column {
            Text(
                text = "",   // ← tu título
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "",   // ← tu detalle
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
```

---

## Piezas listas de la app (una línea)

Estas ya existen. Solo llámalas con tus datos.

```kotlin
IconoHabito(habito = tuHabito)                                   // cuadrado con el ícono de su categoría
IconoHabito(habito = tuHabito, apagado = true)                   // versión gris

TarjetaNivel(puntos = 0)                                         // ← tus puntos

TarjetaMedalla(medalla = MEDALLAS[0], conseguida = true, progreso = 0)   // ← tu medalla
MedallaMini(medalla = MEDALLAS[0], conseguida = true)                    // medalla pequeña redonda

GraficoBarras(
    titulo = "",   // ← tu título
    barras = listOf(Barra("L", 2), Barra("M", 5), Barra("X", 3))   // ← etiqueta y valor de cada barra
)
```
