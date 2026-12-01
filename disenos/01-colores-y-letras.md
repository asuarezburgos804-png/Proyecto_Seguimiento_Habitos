# Colores, letras, esquinas y sombra (para copiar)

Copia la línea que necesites y pégala dentro de tu `Text`, `Surface`, `Icon`, etc.
Lo que dice `// ← tuyo` lo cambias tú. Lo demás ya tiene el estilo de la app.

---

## Imports

```kotlin
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
```

> **No importes** `ui.theme.Surface`: es un color, y choca con el `Surface` de Compose.

---

## Colores

Pega la línea completa dentro de la pieza.

```kotlin
// Verdes
color = MaterialTheme.colorScheme.primary              // verde bosque: botones, títulos de barra
color = MaterialTheme.colorScheme.onPrimary            // blanco: texto encima del verde
color = MaterialTheme.colorScheme.primaryContainer     // verde medio: opción elegida, píldora activa
color = MaterialTheme.colorScheme.onPrimaryContainer   // verde claro: texto encima del verde medio

// Fondos
color = MaterialTheme.colorScheme.background           // crema: fondo de casi todas las pantallas
color = MaterialTheme.colorScheme.surface              // blanco cálido: fondo de login y registro
color = MaterialTheme.colorScheme.surfaceContainerLowest  // blanco: tarjetas, campos, diálogos
color = MaterialTheme.colorScheme.surfaceContainerLow     // gris muy claro: tarjeta apagada
color = MaterialTheme.colorScheme.surfaceContainer        // gris claro: ícono apagado

// Textos
color = MaterialTheme.colorScheme.onBackground         // casi negro: texto normal
color = MaterialTheme.colorScheme.onSurfaceVariant     // gris verdoso: texto secundario
color = MaterialTheme.colorScheme.outline              // gris: placeholder, ayudas

// Bordes
color = MaterialTheme.colorScheme.surfaceVariant       // gris suave: bordes de tarjetas, rieles
color = MaterialTheme.colorScheme.outlineVariant       // gris fino: bordes de campos y píldoras

// Naranja (rachas)
color = MaterialTheme.colorScheme.tertiaryContainer    // naranja: el fueguito
color = MaterialTheme.colorScheme.tertiary             // marrón: número de racha

// Rojo
color = MaterialTheme.colorScheme.error                // rojo: errores, "Eliminar"
color = MaterialTheme.colorScheme.errorContainer       // rosado: fondo de aviso de error
color = MaterialTheme.colorScheme.onErrorContainer     // rojo oscuro: texto encima del rosado
```

En un `Icon` se llama `tint` en vez de `color`:

```kotlin
tint = MaterialTheme.colorScheme.primary
```

Un color más transparente (0f = invisible, 1f = normal):

```kotlin
color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.75f)
```

---

## Letras

Pega la línea dentro de tu `Text`.

```kotlin
style = MaterialTheme.typography.headlineLarge    // 28 · título de pantalla ("Perfil", "Logros")
style = MaterialTheme.typography.headlineMedium   // 24 · título de sección, título de diálogo
style = MaterialTheme.typography.titleLarge       // 18 · nombre en una tarjeta
style = MaterialTheme.typography.titleMedium      // 16 · título de una fila
style = MaterialTheme.typography.bodyLarge        // 16 · texto dentro de un campo
style = MaterialTheme.typography.bodyMedium       // 14 · texto normal
style = MaterialTheme.typography.bodySmall        // 12 · detalles, ayudas, errores
style = MaterialTheme.typography.labelLarge       // 14 · texto de botón
style = MaterialTheme.typography.labelMedium      // 12 · chips, píldoras, barra de abajo
style = MaterialTheme.typography.labelSmall       // 11 · leyendas, textos muy pequeños
```

---

## Textos listos

```kotlin
// Título de pantalla
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.headlineLarge,
    color = MaterialTheme.colorScheme.onBackground
)
```

```kotlin
// Título de sección
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.headlineMedium,
    color = MaterialTheme.colorScheme.onBackground
)
```

```kotlin
// Texto normal
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodyMedium,
    color = MaterialTheme.colorScheme.onBackground
)
```

```kotlin
// Texto gris (secundario)
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodySmall,
    color = MaterialTheme.colorScheme.onSurfaceVariant
)
```

```kotlin
// Texto en verde y negrita
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodyMedium,
    fontWeight = FontWeight.SemiBold,
    color = MaterialTheme.colorScheme.primary
)
```

```kotlin
// Texto centrado
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodyMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
    textAlign = TextAlign.Center,
    modifier = Modifier.fillMaxWidth()
)
```

```kotlin
// Texto que se corta con "..." si es muy largo
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodyMedium,
    maxLines = 1,
    overflow = TextOverflow.Ellipsis
)
```

```kotlin
// Texto en rojo (error)
Text(
    text = "",   // ← tu texto
    style = MaterialTheme.typography.bodySmall,
    color = MaterialTheme.colorScheme.error,
    modifier = Modifier.padding(start = 4.dp, top = 4.dp)
)
```

---

## Esquinas (formas)

Pega la línea dentro de tu `Surface` o `Button`.

```kotlin
shape = RoundedCornerShape(24.dp)    // tarjeta grande
shape = RoundedCornerShape(20.dp)    // tarjeta pequeña (dato)
shape = RoundedCornerShape(12.dp)    // campo de texto, fila, aviso
shape = RoundedCornerShape(8.dp)     // cuadrado del ícono
shape = RoundedCornerShape(50)       // píldora (botones, chips): totalmente redonda
shape = CircleShape                  // círculo
shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)   // solo esquinas de arriba
```

---

## Bordes

```kotlin
border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)   // borde suave de tarjeta
border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)   // borde fino de píldora
border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)          // borde verde (elegido)
border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary)          // borde verde grueso
```

---

## Sombra suave

La forma de la sombra tiene que ser **la misma** que la del `Surface`.

```kotlin
modifier = Modifier.sombraSuave(RoundedCornerShape(24.dp))          // sombra normal
modifier = Modifier.sombraSuave(RoundedCornerShape(24.dp), 2.dp)    // sombra muy leve
modifier = Modifier.sombraSuave(RoundedCornerShape(24.dp), 12.dp)   // sombra fuerte
```

---

## Medidas que se repiten

```kotlin
.padding(horizontal = 24.dp)                 // margen a los lados de la pantalla
.padding(16.dp)                              // espacio dentro de una tarjeta
Arrangement.spacedBy(12.dp)                  // espacio entre tarjetas de una lista
Arrangement.spacedBy(8.dp)                   // espacio entre píldoras
Spacer(Modifier.height(24.dp))               // separación entre secciones
Modifier.size(48.dp)                         // cuadrado del ícono
Modifier.size(18.dp)                         // ícono pequeño (dentro de botón o chip)
```
