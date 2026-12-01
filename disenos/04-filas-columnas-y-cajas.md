# Filas, columnas y cajas (para copiar)

Copia el bloque y pon tus piezas donde dice `// ← tus piezas aquí`. La alineación y los
espacios ya están puestos.

```
Column  → una cosa DEBAJO de otra
Row     → una cosa AL LADO de otra
Box     → una cosa ENCIMA de otra
```

---

## Imports

```kotlin
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.proyecto_seguimiento_habitos.componentes.*
```

---

## Column (una debajo de otra)

**Normal, con margen a los lados de la pantalla:**

```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 24.dp)
) {
    // ← tus piezas aquí
}
```

**Con el mismo espacio entre todas sus piezas:**

```kotlin
Column(
    modifier = Modifier.fillMaxWidth(),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    // ← tus piezas aquí
}
```

**Todo centrado en la pantalla** (de arriba abajo y de lado a lado):

```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
) {
    // ← tus piezas aquí
}
```

**Que se pueda desplazar** (cuando no cabe todo):

```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .padding(24.dp)
) {
    // ← tus piezas aquí
}
```

**Dentro de un `Scaffold`** (no olvides el `padding` que te da):

```kotlin
Scaffold { padding ->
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

---

## Row (una al lado de otra)

**Normal, todo centrado de arriba abajo:**

```kotlin
Row(verticalAlignment = Alignment.CenterVertically) {
    // ← tus piezas aquí
}
```

**Con espacio entre sus piezas:**

```kotlin
Row(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    // ← tus piezas aquí
}
```

**Una cosa a cada punta** (izquierda y derecha):

```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
) {
    Text("")   // ← lo de la izquierda
    Text("")   // ← lo de la derecha
}
```

**Una ocupa todo lo que sobra** (texto largo + algo pequeño al final):

```kotlin
Row(verticalAlignment = Alignment.CenterVertically) {
    Text(
        text = "",   // ← tu texto
        modifier = Modifier.weight(1f)
    )
    Spacer(Modifier.width(12.dp))
    // ← lo pequeño del final (un ícono, un botón)
}
```

**Todas del mismo ancho:**

```kotlin
Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
    Text("", modifier = Modifier.weight(1f))   // ← tu pieza 1
    Text("", modifier = Modifier.weight(1f))   // ← tu pieza 2
    Text("", modifier = Modifier.weight(1f))   // ← tu pieza 3
}
```

**Repartidas con el mismo espacio alrededor** (como la barra de abajo):

```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceAround,
    verticalAlignment = Alignment.CenterVertically
) {
    // ← tus piezas aquí
}
```

---

## Box (una encima de otra)

**Algo centrado dentro de una caja:**

```kotlin
Box(
    modifier = Modifier.size(48.dp),
    contentAlignment = Alignment.Center
) {
    // ← tu pieza
}
```

**Cosas pegadas a las esquinas** (sobre una imagen o tarjeta):

```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(200.dp)
) {
    // ← lo del fondo va PRIMERO
    Text("", modifier = Modifier.align(Alignment.TopStart).padding(12.dp))     // ← arriba izquierda
    Text("", modifier = Modifier.align(Alignment.TopEnd).padding(12.dp))       // ← arriba derecha
    Text("", modifier = Modifier.align(Alignment.Center))                     // ← centro
    Text("", modifier = Modifier.align(Alignment.BottomEnd).padding(12.dp))    // ← abajo derecha
}
```

---

## Spacer (espacio vacío)

```kotlin
Spacer(Modifier.height(16.dp))   // dentro de un Column: espacio hacia abajo
Spacer(Modifier.width(16.dp))    // dentro de un Row: espacio hacia el lado
Spacer(Modifier.weight(1f))      // dentro de un Row/Column: empuja lo que sigue al final
```

---

## Línea separadora

```kotlin
HorizontalDivider(
    modifier = Modifier.padding(vertical = 16.dp),
    color = MaterialTheme.colorScheme.surfaceVariant
)
```

**Punto separador** (· entre dos textos):

```kotlin
Box(
    Modifier
        .size(4.dp)
        .background(MaterialTheme.colorScheme.outlineVariant, CircleShape)
)
```

---

## Barra de progreso

**Con la pieza de la app:**

```kotlin
BarraProgreso(
    avance = 0.5f,   // ← de 0f a 1f (0.5f = 50 %)
    colorRiel = MaterialTheme.colorScheme.surfaceVariant,
    colorAvance = MaterialTheme.colorScheme.primary
)
```

**A mano** (por si la quieres más gruesa o de otro color):

```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(8.dp)
        .clip(RoundedCornerShape(50))
        .background(MaterialTheme.colorScheme.surfaceVariant)
) {
    Box(
        modifier = Modifier
            .fillMaxWidth(0.5f)   // ← de 0f a 1f
            .fillMaxHeight()
            .clip(RoundedCornerShape(50))
            .background(MaterialTheme.colorScheme.primary)
    )
}
```

---

## FlowRow (al lado, y baja de línea si no cabe)

Pon `@OptIn(ExperimentalLayoutApi::class)` encima del `@Composable` de tu pantalla.

```kotlin
FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp)
) {
    // ← tus píldoras o chips aquí
}
```

---

## LazyColumn (lista larga que se desplaza)

**Con piezas sueltas:**

```kotlin
LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    item {
        // ← una pieza (un título, por ejemplo)
    }
    item {
        // ← otra pieza
    }
}
```

**Con una lista:**

```kotlin
LazyColumn(
    modifier = Modifier.fillMaxSize(),
    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
) {
    items(listOf<String>()) { elemento ->   // ← tu lista
        Text(elemento)                      // ← cómo se ve cada uno
    }
}
```

**Dentro de un `Scaffold`:**

```kotlin
Scaffold { padding ->
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(padding),
        contentPadding = PaddingValues(horizontal = 24.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // ← item { } o items(lista) { }
    }
}
```

---

## LazyRow (lista que se desplaza de lado)

```kotlin
LazyRow(
    contentPadding = PaddingValues(horizontal = 24.dp),
    horizontalArrangement = Arrangement.spacedBy(12.dp)
) {
    items(listOf<String>()) { elemento ->   // ← tu lista
        Text(elemento)                      // ← cómo se ve cada uno
    }
}
```
