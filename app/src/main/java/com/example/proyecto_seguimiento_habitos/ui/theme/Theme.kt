package com.example.proyecto_seguimiento_habitos.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

// Opciones de tema que puede elegir el usuario
object Temas {
    const val SISTEMA = "SISTEMA"   // igual que el teléfono
    const val CLARO = "CLARO"
    const val OSCURO = "OSCURO"
}

// ¿La app se está viendo en modo oscuro? (para los pocos colores que no salen del tema)
val LocalTemaOscuro = staticCompositionLocalOf { false }

// Colores claros (como en los mockups). El color principal cambia según el acento elegido.
private fun esquemaClaro(acento: Acento): ColorScheme = lightColorScheme(
    primary = acento.claroPrimary,
    onPrimary = OnPrimary,
    primaryContainer = acento.claroContainer,
    onPrimaryContainer = acento.claroOnContainer,
    inversePrimary = acento.oscuroPrimary,
    secondary = Secondary,
    onSecondary = OnSecondary,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    tertiary = Tertiary,
    onTertiary = OnTertiary,
    tertiaryContainer = TertiaryContainer,
    onTertiaryContainer = OnTertiaryContainer,
    error = Error,
    onError = OnError,
    errorContainer = ErrorContainer,
    onErrorContainer = OnErrorContainer,
    background = Crema,
    onBackground = OnSurface,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,
    surfaceTint = acento.claroContainer,
    surfaceContainerLowest = SurfaceContainerLowest,
    surfaceContainerLow = SurfaceContainerLow,
    surfaceContainer = SurfaceContainer,
    surfaceContainerHigh = SurfaceContainerHigh,
    surfaceContainerHighest = SurfaceContainerHighest,
    outline = Outline,
    outlineVariant = OutlineVariant,
    inverseSurface = InverseSurface,
    inverseOnSurface = InverseOnSurface
)

// Colores oscuros: fondos casi negros y textos claros
private fun esquemaOscuro(acento: Acento): ColorScheme = darkColorScheme(
    primary = acento.oscuroPrimary,
    onPrimary = acento.oscuroOnPrimary,
    primaryContainer = acento.oscuroContainer,
    onPrimaryContainer = acento.oscuroOnContainer,
    inversePrimary = acento.claroPrimary,
    secondary = OscuroSecondary,
    onSecondary = OscuroOnSecondary,
    secondaryContainer = OscuroSecondaryContainer,
    onSecondaryContainer = OscuroOnSecondaryContainer,
    tertiary = OscuroTertiary,
    onTertiary = OscuroOnTertiary,
    tertiaryContainer = OscuroTertiaryContainer,
    onTertiaryContainer = OscuroOnTertiaryContainer,
    error = OscuroError,
    onError = OscuroOnError,
    errorContainer = OscuroErrorContainer,
    onErrorContainer = OscuroOnErrorContainer,
    background = OscuroBackground,
    onBackground = OscuroOnSurface,
    surface = OscuroSurface,
    onSurface = OscuroOnSurface,
    surfaceVariant = OscuroSurfaceVariant,
    onSurfaceVariant = OscuroOnSurfaceVariant,
    surfaceTint = acento.oscuroPrimary,
    surfaceContainerLowest = OscuroContainerLowest,
    surfaceContainerLow = OscuroContainerLow,
    surfaceContainer = OscuroContainer,
    surfaceContainerHigh = OscuroContainerHigh,
    surfaceContainerHighest = OscuroContainerHighest,
    outline = OscuroOutline,
    outlineVariant = OscuroOutlineVariant,
    inverseSurface = OscuroInverseSurface,
    inverseOnSurface = OscuroInverseOnSurface
)

// Esquinas redondeadas del diseño (sm 4, default 8, md 12, lg 16, xl 24)
private val MindfulShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

// ¿Hay que usar modo oscuro con este tema? (SISTEMA = lo que tenga el teléfono)
@Composable
fun usarModoOscuro(tema: String): Boolean = when (tema) {
    Temas.CLARO -> false
    Temas.OSCURO -> true
    else -> isSystemInDarkTheme()
}

// Tema de la app
// tema = Temas.SISTEMA / CLARO / OSCURO ; acento = id del color principal (ver Acentos)
@Composable
fun Proyecto_Seguimiento_HabitosTheme(
    tema: String = Temas.CLARO,
    acento: String = Acentos.VERDE.id,
    content: @Composable () -> Unit
) {
    val oscuro = usarModoOscuro(tema)
    val colorAcento = Acentos.buscar(acento)
    val colores = if (oscuro) esquemaOscuro(colorAcento) else esquemaClaro(colorAcento)

    ////////////////// Interfaz: tema Material 3
    CompositionLocalProvider(LocalTemaOscuro provides oscuro) {
        MaterialTheme(
            colorScheme = colores,
            typography = Typography,
            shapes = MindfulShapes,
            content = content
        )
    }
    ////////////////////////
}
