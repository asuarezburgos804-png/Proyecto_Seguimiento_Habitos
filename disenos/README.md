# Diseños de la app (catálogo de componentes)

Esta carpeta **no forma parte de la app**: no se compila ni se instala.

**Archivos 01 al 06: código para copiar y pegar.** Cada pieza (botón, campo, tarjeta,
barra, diálogo...) ya trae el estilo de la app: colores, esquinas, bordes y espacios.
Tú solo cambias lo que dice `// ← tuyo` (el texto, tu variable o la acción). Cada archivo
empieza con sus `import` listos para copiar.

Del 07 en adelante son guías y ejercicios paso a paso.

## Índice

| Archivo | Qué contiene |
|---|---|
| [01-colores-y-letras.md](01-colores-y-letras.md) | Para copiar: líneas de color, letra, esquinas, bordes y sombra, y textos listos |
| [02-botones.md](02-botones.md) | Para copiar: botón principal, secundario, rojo, de texto, de ícono, redondo, dos del mismo ancho y cuadro seleccionable |
| [03-campos-de-texto.md](03-campos-de-texto.md) | Para copiar: campo simple, con error, de números, contraseña, de varias líneas, casilla y selector |
| [04-filas-columnas-y-cajas.md](04-filas-columnas-y-cajas.md) | Para copiar: Column, Row, Box, Spacer, separador, barra de progreso, FlowRow, LazyColumn y LazyRow |
| [05-tarjetas-y-chips.md](05-tarjetas-y-chips.md) | Para copiar: tarjetas, íconos con fondo, píldoras, chips, avisos, mensaje vacío y filas de opción |
| [06-barras-dialogos-y-hojas.md](06-barras-dialogos-y-hojas.md) | Para copiar: Scaffold, barra de arriba, barra de abajo, snackbar, diálogos, reloj y hoja de opciones |
| [07-ventanas.md](07-ventanas.md) | Cada pantalla de la app y qué piezas usa |
| [08-crear-una-ventana-nueva.md](08-crear-una-ventana-nueva.md) | Paso a paso para crear una ventana nueva y conectarla a la navegación |
| [09-guardar-texto-en-firebase.md](09-guardar-texto-en-firebase.md) | Paso a paso para guardar en Firestore lo que el usuario escribe y mostrarlo en una lista |
| [10-formulario-de-3-campos.md](10-formulario-de-3-campos.md) | Paso a paso para que `PantallaNueva` tenga un formulario de 3 campos que se guardan juntos |
| [11-detalle-de-medalla.md](11-detalle-de-medalla.md) | Paso a paso para que al tocar una medalla en Logros se abra su pantalla de detalle (navegación con id) |
| [12-editar-desde-progreso.md](12-editar-desde-progreso.md) | Paso a paso para poner un lápiz en Progreso que abra la edición del hábito elegido y vuelva |
| [13-iconos.md](13-iconos.md) | Todos los íconos que usa la app: para qué sirve cada uno, dónde aparece y su import |
| [14-ejercicio-detalle-de-habito.md](14-ejercicio-detalle-de-habito.md) | Ejercicio de solo diseño: armar la pantalla "Detalle del hábito" con las piezas de la app (con pistas y solución) |
| [15-ejercicio-pasar-dato.md](15-ejercicio-pasar-dato.md) | Ejercicio 1 (fácil): pasar el nombre escrito a otra pantalla por la ruta |
| [16-ejercicio-barra-inferior.md](16-ejercicio-barra-inferior.md) | Ejercicio 2 (medio): mini Tienda de 3 pantallas con tu propia barra inferior |
| [17-ejercicio-estado-compartido.md](17-ejercicio-estado-compartido.md) | Ejercicio 3 (difícil): un carrito compartido entre las 3 pantallas de la Tienda con un ViewModel |
| [18-guia-ejercicios-de-diseno.md](18-guia-ejercicios-de-diseno.md) | **Para la reunión:** el método (botón → ventana nueva → diseño), la plantilla con todos los imports y el diccionario "lo que te dicen → lo que escribes" |
| [19-ejercicios-de-diseno.md](19-ejercicios-de-diseno.md) | **Para la reunión:** 10 ejercicios de diseño, cada uno en su ventana (rows, bordes redondeados, ancho/alto, círculos, Box, molde...), con pistas, solución y retos relámpago |

## Dónde está cada cosa en el código

```
proyecto_seguimiento_habitos/
├── MainActivity.kt          ← arranque de la app y navegación (rutas de cada ventana)
├── ui/theme/                ← Color.kt, Type.kt, Theme.kt
├── componentes/
│   ├── Componentes.kt       ← sombraSuave, CampoTexto, BotonPrincipal, BotonSecundario,
│   │                          TextoError, iconoCategoria
│   ├── HabitoAcciones.kt    ← OpcionesHabitoSheet, DialogoEliminar, IconoHabito, BarraNavegacion
│   ├── Estadisticas.kt      ← BarraProgreso, TarjetaNivel, TarjetaEstadistica, GraficoBarras
│   ├── Medallas.kt          ← TarjetaMedalla, MedallaMini, FilaMedallas, DialogoMedallaNueva
│   └── Perfil.kt            ← AvatarUsuario, DialogoEditarPerfil
└── pantallas/
    ├── LoginScreen.kt       ← "login"
    ├── RegisterScreen.kt    ← "register"
    ├── DashboardScreen.kt   ← "inicio"
    ├── CrearHabitoScreen.kt ← "crear" y "editar/{id}"
    ├── CalendarioScreen.kt  ← "calendario" y "calendario/{id}"
    ├── PerfilScreen.kt      ← "perfil"
    └── LogrosScreen.kt      ← "logros"
```

## Regla general de los diseños

Casi todo se arma con **`Surface`** (una caja con color, forma redondeada y borde)
y dentro un **`Row`** (cosas en fila) o un **`Column`** (cosas una debajo de otra).

```
Surface  ← fondo, esquinas redondeadas, borde, sombra
 └─ Row / Column  ← cómo se ordena lo de adentro
     ├─ Icon
     ├─ Spacer   ← espacio vacío entre elementos
     └─ Text
```

Los colores se piden al tema: `MaterialTheme.colorScheme.primary`, `...surface`, etc.
Las letras igual: `MaterialTheme.typography.headlineLarge`, `...bodyMedium`, etc.

Medidas que se repiten en toda la app:

| Qué | Medida |
|---|---|
| Margen a los lados de la pantalla | `24.dp` |
| Esquinas de tarjetas grandes | `RoundedCornerShape(24.dp)` |
| Esquinas de campos y filas | `RoundedCornerShape(12.dp)` |
| Píldoras (botones, chips) | `RoundedCornerShape(50)` (totalmente redondas) |
| Espacio entre tarjetas de una lista | `12.dp` |
