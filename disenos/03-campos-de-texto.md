# Campos de texto y casillas (para copiar)

Copia el bloque y cambia solo lo que dice `// ← tuyo`. El estilo (fondo blanco, esquinas
de 12, borde verde al escribir) ya está puesto.

**Lo único que siempre pones tú** es la variable del campo. Va arriba, dentro de tu
pantalla:

```kotlin
var miTexto by rememberSaveable { mutableStateOf("") }   // ← cambia "miTexto" por tu nombre
```

---

## Imports

```kotlin
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
```

---

## 1. Campo de texto (pieza de la app)

```kotlin
CampoTexto(
    valor = "",                  // ← tu variable
    onValorChange = { },         // ← { tuVariable = it }
    placeholder = "",            // ← texto gris de ayuda, ej. "Escribe tu nombre"
    icono = Icons.Outlined.Person   // ← tu ícono
)
```

---

## 2. Campo con etiqueta, error y ayuda

- **Etiqueta:** texto gris encima del campo.
- **Error:** texto rojo debajo. Si es `null`, no sale.
- **Ayuda:** texto gris debajo, solo cuando no hay error.

```kotlin
CampoTexto(
    valor = "",                  // ← tu variable
    onValorChange = { },         // ← { tuVariable = it; tuError = null }
    etiqueta = "",               // ← ej. "Nombre"
    placeholder = "",            // ← ej. "Escribe tu nombre"
    icono = Icons.Outlined.Person,  // ← tu ícono
    error = null,                // ← tu variable de error
    ayuda = ""                   // ← ej. "Como aparecerá en tu perfil"
)
```

---

## 3. Campo de solo números

Abre el teclado de números.

```kotlin
CampoTexto(
    valor = "",                  // ← tu variable
    onValorChange = { },         // ← { tuVariable = it }
    placeholder = "",            // ← ej. "Precio"
    icono = Icons.Outlined.Repeat,  // ← tu ícono
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
)
```

**Otros teclados** (cambia `KeyboardType.Number` por):

```kotlin
KeyboardType.Email      // con @ a la mano
KeyboardType.Phone      // de teléfono
KeyboardType.Decimal    // números con punto
KeyboardType.Password   // contraseña
```

---

## 4. Campo de contraseña con ojito

Necesita **una variable más** para saber si se ve o no:

```kotlin
var verPassword by rememberSaveable { mutableStateOf(false) }
```

```kotlin
CampoTexto(
    valor = "",                  // ← tu variable
    onValorChange = { },         // ← { tuVariable = it }
    placeholder = "Contraseña",
    icono = Icons.Outlined.Lock,
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
    visualTransformation = if (verPassword) VisualTransformation.None
                           else PasswordVisualTransformation(),
    iconoFinal = {
        IconButton(onClick = { verPassword = !verPassword }) {
            Icon(
                imageVector = if (verPassword) Icons.Outlined.VisibilityOff
                              else Icons.Outlined.Visibility,
                contentDescription = "Mostrar u ocultar",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
)
```

---

## 5. Campo de varias líneas (para notas o comentarios)

`CampoTexto` es de una sola línea, así que este va a mano, con el mismo estilo.

```kotlin
OutlinedTextField(
    value = "",                  // ← tu variable
    onValueChange = { },         // ← { tuVariable = it }
    placeholder = { Text("", color = MaterialTheme.colorScheme.outline) },   // ← tu texto de ayuda
    leadingIcon = {
        Icon(Icons.Outlined.Edit, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    },
    minLines = 3,                // ← cuántas líneas se ven
    shape = RoundedCornerShape(12.dp),
    textStyle = MaterialTheme.typography.bodyLarge,
    colors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
    ),
    modifier = Modifier.fillMaxWidth()
)
```

---

## 6. Campo a mano (de una línea, mismo estilo que `CampoTexto`)

Por si quieres cambiarle algo que `CampoTexto` no deja.

```kotlin
OutlinedTextField(
    value = "",                  // ← tu variable
    onValueChange = { },         // ← { tuVariable = it }
    placeholder = { Text("", color = MaterialTheme.colorScheme.outline) },   // ← tu texto de ayuda
    leadingIcon = {
        Icon(Icons.Outlined.Mail, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)   // ← tu ícono
    },
    singleLine = true,
    shape = RoundedCornerShape(12.dp),
    textStyle = MaterialTheme.typography.bodyLarge,
    colors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
    ),
    modifier = Modifier.fillMaxWidth()
)
```

---

## 7. Etiqueta gris encima de un grupo de opciones

```kotlin
Text(
    text = "",   // ← ej. "Categoría"
    style = MaterialTheme.typography.bodyMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
    modifier = Modifier.padding(start = 4.dp, bottom = 12.dp)
)
```

---

## 8. Texto de error suelto (debajo de un grupo de opciones)

**Con la pieza de la app** (si es `null`, no sale nada):

```kotlin
TextoError(null)   // ← tu variable de error
```

---

## 9. Casilla con texto (toda la fila se puede tocar)

Necesita su variable:

```kotlin
var marcado by rememberSaveable { mutableStateOf(false) }
```

```kotlin
Row(
    modifier = Modifier
        .fillMaxWidth()
        .toggleable(
            value = marcado,
            role = Role.Checkbox,
            onValueChange = { marcado = it }
        )
        .padding(vertical = 4.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Checkbox(
        checked = marcado,
        onCheckedChange = null,
        colors = CheckboxDefaults.colors(
            checkedColor = MaterialTheme.colorScheme.primary,
            uncheckedColor = MaterialTheme.colorScheme.outline
        )
    )
    Spacer(Modifier.width(8.dp))
    Text(
        text = "",   // ← tu texto, ej. "Mantener sesión iniciada"
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary
    )
}
```

---

## 10. Algo que parece campo pero se toca (abre un reloj, una lista, etc.)

```kotlin
Surface(
    onClick = { },   // ← tu acción, ej. { mostrarReloj = true }
    shape = RoundedCornerShape(12.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier
        .fillMaxWidth()
        .heightIn(min = 56.dp)
        .sombraSuave(RoundedCornerShape(12.dp), 2.dp)
) {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Outlined.Schedule,   // ← tu ícono
            contentDescription = null,
            tint = MaterialTheme.colorScheme.outline
        )
        Spacer(Modifier.width(12.dp))
        Text(
            text = "",   // ← tu texto, ej. "Sin hora"
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
```
