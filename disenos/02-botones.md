# Botones (para copiar)

Copia el bloque y cambia solo lo que dice `// ← tuyo`. Los colores, formas y tamaños
ya tienen el estilo de la app.

---

## Imports

```kotlin
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.automirrored.outlined.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
```

---

## 1. Botón principal (píldora verde, el que más resalta)

**Con la pieza de la app:**

```kotlin
BotonPrincipal(
    texto = "",          // ← tu texto
    onClick = { }        // ← tu acción
)
```

**Con ícono al inicio y sin flecha al final:**

```kotlin
BotonPrincipal(
    texto = "",                         // ← tu texto
    onClick = { },                      // ← tu acción
    iconoInicio = Icons.Outlined.Save,  // ← tu ícono
    iconoFinal = null
)
```

**A mano** (por si quieres cambiarle algo):

```kotlin
Button(
    onClick = { },   // ← tu acción
    shape = RoundedCornerShape(50),
    colors = ButtonDefaults.buttonColors(
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary
    ),
    modifier = Modifier
        .fillMaxWidth()
        .height(56.dp)
        .sombraSuave(RoundedCornerShape(50))
) {
    Text("", style = MaterialTheme.typography.labelLarge)   // ← tu texto
    Spacer(Modifier.width(8.dp))
    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
}
```

---

## 2. Botón secundario (píldora con borde verde)

**Con la pieza de la app:**

```kotlin
BotonSecundario(
    texto = "",      // ← tu texto
    onClick = { }    // ← tu acción
)
```

**Con ícono:**

```kotlin
BotonSecundario(
    texto = "",                            // ← tu texto
    onClick = { },                         // ← tu acción
    icono = Icons.AutoMirrored.Outlined.Logout   // ← tu ícono
)
```

**En rojo** (para borrar o salir):

```kotlin
BotonSecundario(
    texto = "",                                   // ← tu texto
    onClick = { },                                // ← tu acción
    icono = Icons.Outlined.DeleteOutline,
    color = MaterialTheme.colorScheme.error
)
```

**A mano:**

```kotlin
OutlinedButton(
    onClick = { },   // ← tu acción
    shape = RoundedCornerShape(50),
    border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
    modifier = Modifier
        .fillMaxWidth()
        .height(52.dp)
) {
    Text("", style = MaterialTheme.typography.labelLarge)   // ← tu texto
}
```

---

## 3. Botón de solo texto

```kotlin
TextButton(onClick = { }) {   // ← tu acción
    Text(
        text = "",            // ← tu texto
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.primary
    )
}
```

**En rojo:**

```kotlin
TextButton(onClick = { }) {   // ← tu acción
    Text(
        text = "",            // ← tu texto
        color = MaterialTheme.colorScheme.error,
        fontWeight = FontWeight.SemiBold
    )
}
```

**Con ícono:**

```kotlin
TextButton(onClick = { }) {   // ← tu acción
    Icon(Icons.Outlined.Delete, contentDescription = null, modifier = Modifier.size(18.dp))   // ← tu ícono
    Spacer(Modifier.width(8.dp))
    Text("")                  // ← tu texto
}
```

---

## 4. Botón de solo ícono

```kotlin
IconButton(onClick = { }) {   // ← tu acción
    Icon(
        Icons.Outlined.Edit,  // ← tu ícono
        contentDescription = "",   // ← qué hace, ej. "Editar"
        tint = MaterialTheme.colorScheme.onSurfaceVariant
    )
}
```

**En verde:**

```kotlin
IconButton(onClick = { }) {   // ← tu acción
    Icon(
        Icons.Filled.ChevronRight,   // ← tu ícono
        contentDescription = "",
        tint = MaterialTheme.colorScheme.primary
    )
}
```

---

## 5. Botón redondo con ícono (círculo blanco con borde)

```kotlin
Surface(
    onClick = { },   // ← tu acción
    shape = CircleShape,
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f)),
    modifier = Modifier.size(40.dp)
) {
    Box(contentAlignment = Alignment.Center) {
        Icon(
            Icons.AutoMirrored.Outlined.ArrowBack,   // ← tu ícono
            contentDescription = "",
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(20.dp)
        )
    }
}
```

---

## 6. Dos botones uno al lado del otro (mismo ancho)

```kotlin
Row(
    horizontalArrangement = Arrangement.spacedBy(12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    BotonSecundario(
        texto = "",        // ← tu texto
        onClick = { },     // ← tu acción
        modifier = Modifier.weight(1f)
    )
    BotonPrincipal(
        texto = "",        // ← tu texto
        onClick = { },     // ← tu acción
        iconoFinal = null,
        modifier = Modifier.weight(1f)
    )
}
```

---

## 7. Cuadro seleccionable (como "Diario / Días específicos / X por semana")

Cambia `elegido` por tu variable o condición.

```kotlin
val elegido = false   // ← tu variable, ej. frecuencia == "DIARIO"

Surface(
    onClick = { },    // ← tu acción
    shape = RoundedCornerShape(12.dp),
    color = if (elegido) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.1f)
            else MaterialTheme.colorScheme.surfaceContainerLowest,
    contentColor = if (elegido) MaterialTheme.colorScheme.primary
                   else MaterialTheme.colorScheme.onSurfaceVariant,
    border = BorderStroke(
        1.dp,
        if (elegido) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
    ),
    modifier = Modifier.heightIn(min = 56.dp)
) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(12.dp)) {
        Text(
            text = "",   // ← tu texto
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center
        )
    }
}
```

Para poner 3 del mismo ancho, mételos en un `Row(horizontalArrangement = Arrangement.spacedBy(8.dp))`
y a cada uno ponle `Modifier.weight(1f)` en su `modifier`.

---

## 8. Botón simple de Material (sin estilo de la app)

Para pantallas de práctica rápidas.

```kotlin
Button(onClick = { }) {   // ← tu acción
    Text("")              // ← tu texto
}
```
