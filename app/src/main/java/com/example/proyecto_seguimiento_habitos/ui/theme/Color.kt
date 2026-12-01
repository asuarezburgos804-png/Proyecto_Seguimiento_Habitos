package com.example.proyecto_seguimiento_habitos.ui.theme

import androidx.compose.ui.graphics.Color

// Paleta "Mindful Habit Tracker" (mockups de Stitch)
val Primary = Color(0xFF14422D)              // verde bosque
val OnPrimary = Color(0xFFFFFFFF)
val PrimaryContainer = Color(0xFF2D5A43)
val OnPrimaryContainer = Color(0xFF9FCFB2)
val PrimaryFixed = Color(0xFFBCEECF)

val Secondary = Color(0xFF5F5F57)
val OnSecondary = Color(0xFFFFFFFF)
val SecondaryContainer = Color(0xFFE2E0D6)
val OnSecondaryContainer = Color(0xFF64635B)

val Tertiary = Color(0xFF5E2D00)
val OnTertiary = Color(0xFFFFFFFF)
val TertiaryContainer = Color(0xFF804000)    // naranja de rachas
val OnTertiaryContainer = Color(0xFFFFB47E)
val TertiaryFixed = Color(0xFFFFDCC5)

val Error = Color(0xFFBA1A1A)
val OnError = Color(0xFFFFFFFF)
val ErrorContainer = Color(0xFFFFDAD6)
val OnErrorContainer = Color(0xFF93000A)

val Crema = Color(0xFFF5F2E8)                // fondo cálido
val Surface = Color(0xFFFCF9F8)
val OnSurface = Color(0xFF1C1B1B)
val OnSurfaceVariant = Color(0xFF414943)
val SurfaceVariant = Color(0xFFE5E2E1)
val SurfaceContainerLowest = Color(0xFFFFFFFF)
val SurfaceContainerLow = Color(0xFFF6F3F2)
val SurfaceContainer = Color(0xFFF0EDED)
val SurfaceContainerHigh = Color(0xFFEAE7E7)
val SurfaceContainerHighest = Color(0xFFE5E2E1)
val Outline = Color(0xFF717973)
val OutlineVariant = Color(0xFFC0C9C1)
val InverseSurface = Color(0xFF313030)
val InverseOnSurface = Color(0xFFF3F0EF)
val InversePrimary = Color(0xFFA1D1B4)

////////////////// Modo oscuro (fondos oscuros, textos claros)
val OscuroBackground = Color(0xFF121412)
val OscuroSurface = Color(0xFF151715)
val OscuroOnSurface = Color(0xFFE5E2E1)
val OscuroSurfaceVariant = Color(0xFF414943)
val OscuroOnSurfaceVariant = Color(0xFFC0C9C1)
val OscuroContainerLowest = Color(0xFF1A1C1A)
val OscuroContainerLow = Color(0xFF1F221F)
val OscuroContainer = Color(0xFF242724)
val OscuroContainerHigh = Color(0xFF2C2F2C)
val OscuroContainerHighest = Color(0xFF363936)
val OscuroOutline = Color(0xFF8A938C)
val OscuroOutlineVariant = Color(0xFF414943)
val OscuroInverseSurface = Color(0xFFE5E2E1)
val OscuroInverseOnSurface = Color(0xFF313030)

val OscuroSecondary = Color(0xFFC8C7BD)
val OscuroOnSecondary = Color(0xFF30312A)
val OscuroSecondaryContainer = Color(0xFF3A3B34)
val OscuroOnSecondaryContainer = Color(0xFFE4E3D8)

val OscuroTertiary = Color(0xFFFFB688)
val OscuroOnTertiary = Color(0xFF512400)
val OscuroTertiaryContainer = Color(0xFFF09040)  // naranja de rachas (más vivo para verse en lo oscuro)
val OscuroOnTertiaryContainer = Color(0xFF2B1100)

val OscuroError = Color(0xFFFFB4AB)
val OscuroOnError = Color(0xFF690005)
val OscuroErrorContainer = Color(0xFF93000A)
val OscuroOnErrorContainer = Color(0xFFFFDAD6)

////////////////// Colores principales que puede elegir el usuario (acentos)
// Cada acento tiene su versión para modo claro y para modo oscuro
data class Acento(
    val id: String,
    val nombre: String,
    val claroPrimary: Color,
    val claroContainer: Color,
    val claroOnContainer: Color,
    val oscuroPrimary: Color,
    val oscuroOnPrimary: Color,
    val oscuroContainer: Color,
    val oscuroOnContainer: Color
)

object Acentos {
    val VERDE = Acento(
        "VERDE", "Verde bosque",
        Primary, PrimaryContainer, OnPrimaryContainer,
        Color(0xFFA1D1B4), Color(0xFF0B3823), Color(0xFF2D5A43), Color(0xFFBCEECF)
    )
    val AZUL = Acento(
        "AZUL", "Azul océano",
        Color(0xFF1A3D63), Color(0xFF2E5A88), Color(0xFFB5D2F5),
        Color(0xFFA8C8F0), Color(0xFF0A2E52), Color(0xFF2E5A88), Color(0xFFD4E4FA)
    )
    val MORADO = Acento(
        "MORADO", "Morado lavanda",
        Color(0xFF3E2A63), Color(0xFF5A4385), Color(0xFFD2C2F2),
        Color(0xFFCDBDF5), Color(0xFF2A1752), Color(0xFF5A4385), Color(0xFFE8DDFF)
    )
    val TERRACOTA = Acento(
        "TERRACOTA", "Terracota",
        Color(0xFF6B2E12), Color(0xFF8C4423), Color(0xFFFFC3A5),
        Color(0xFFFFB596), Color(0xFF4A1A04), Color(0xFF8C4423), Color(0xFFFFDBCC)
    )
    val VINO = Acento(
        "VINO", "Rosa vino",
        Color(0xFF5E1F3A), Color(0xFF7D3253), Color(0xFFF5B8D0),
        Color(0xFFF5B3CE), Color(0xFF45102A), Color(0xFF7D3253), Color(0xFFFFD9E5)
    )

    val LISTA = listOf(VERDE, AZUL, MORADO, TERRACOTA, VINO)

    // Busca un acento por su id (si no existe, verde)
    fun buscar(id: String): Acento = LISTA.find { it.id == id } ?: VERDE
}
