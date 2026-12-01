package com.example.proyecto_seguimiento_habitos.modelo

import java.time.LocalDate

// Frases motivacionales: sale una distinta cada día (la misma durante todo el día).
// Se ven en el inicio y llegan en una notificación por la mañana.

// Hora de la notificación con la frase del día
const val HORA_FRASE = "08:00"

val FRASES = listOf(
    "Pequeños pasos cada día llevan a grandes cambios.",
    "No tienes que ser perfecto, solo constante.",
    "Hoy es un buen día para cumplir lo que te prometiste.",
    "La disciplina es elegir entre lo que quieres ahora y lo que más quieres.",
    "Cada vez que marcas un hábito, votas por la persona que quieres ser.",
    "Un mal día no borra todo tu progreso. Sigue.",
    "Lo que haces todos los días importa más que lo que haces de vez en cuando.",
    "Empieza donde estás, usa lo que tienes, haz lo que puedas.",
    "La motivación te pone en marcha; el hábito te mantiene en camino.",
    "Si te cuesta, es porque estás creciendo.",
    "No cuentes los días, haz que los días cuenten.",
    "Tu racha no es un número, es una promesa contigo mismo.",
    "Hazlo aunque sea un poquito. Un poquito también suma.",
    "El mejor momento para empezar fue ayer. El segundo mejor es hoy.",
    "Celebra lo que ya lograste: llegaste hasta aquí.",
    "La constancia vence al talento cuando el talento no es constante.",
    "Cuida tus hábitos y ellos cuidarán de ti.",
    "Hoy solo necesitas ganarle a la versión de ayer.",
    "Repetir también es avanzar.",
    "Un hábito a la vez, un día a la vez.",
    "Las metas grandes se construyen con días pequeños.",
    "Cuando no tengas ganas, recuerda por qué empezaste.",
    "Ser constante es la forma más silenciosa de ser valiente.",
    "Lo difícil se vuelve fácil cuando se vuelve costumbre.",
    "No se trata de tener tiempo, se trata de hacer tiempo.",
    "Tu futuro se está escribiendo con lo que haces hoy.",
    "Fallar un día es humano; volver al día siguiente es lo que importa.",
    "La paciencia y la constancia lo logran todo.",
    "Hoy también cuenta.",
    "Sigue sumando: cada check es un paso más."
)

// Frase del día: cambia cada día y se repite cuando se acaba la lista
fun fraseDelDia(): String {
    val diaDelAno = LocalDate.now().dayOfYear
    return FRASES[diaDelAno % FRASES.size]
}
