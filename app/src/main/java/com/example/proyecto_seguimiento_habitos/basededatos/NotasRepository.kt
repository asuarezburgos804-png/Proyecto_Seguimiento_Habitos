package com.example.proyecto_seguimiento_habitos.basededatos

import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

// Notas del diario: un comentario corto por día.
// Ruta: usuarios/{uid}/notas/{fecha}   (fecha = "yyyy-MM-dd", así hay una sola nota por día)
object NotasRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    // Colección de notas del usuario con sesión (null si no hay sesión)
    private fun coleccion(): CollectionReference? {
        val uid = auth.currentUser?.uid ?: return null
        return db.collection("usuarios").document(uid).collection("notas")
    }

    // Escucha las notas en tiempo real. Devuelve un mapa fecha -> texto.
    fun escucharNotas(onCambio: (Map<String, String>) -> Unit): ListenerRegistration? {
        val coleccion = coleccion() ?: return null
        return coleccion.addSnapshotListener { consulta, error ->
            if (error != null || consulta == null) return@addSnapshotListener
            val notas = mutableMapOf<String, String>()
            for (documento in consulta.documents) {
                val texto = documento.getString("texto") ?: ""
                if (texto.isNotBlank()) notas[documento.id] = texto
            }
            onCambio(notas)
        }
    }

    // Guarda (o reemplaza) la nota de un día. Si el texto está vacío, la borra.
    fun guardarNota(fecha: String, texto: String, onError: (String) -> Unit) {
        val coleccion = coleccion() ?: return
        val limpio = texto.trim()
        if (limpio.isEmpty()) {
            coleccion.document(fecha).delete()
                .addOnFailureListener { onError("No se pudo borrar la nota.") }
            return
        }
        val datos = hashMapOf(
            "texto" to limpio,
            "fechaEdicion" to Timestamp.now()
        )
        coleccion.document(fecha).set(datos)
            .addOnFailureListener { onError("No se pudo guardar la nota.") }
    }
}
