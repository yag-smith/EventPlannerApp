package com.tecsup.eventplannerapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.ktx.auth
import com.google.firebase.firestore.ktx.firestore
import com.google.firebase.ktx.Firebase
import com.tecsup.eventplannerapp.data.model.Evento
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


class EventViewModel : ViewModel() {
    private val db = Firebase.firestore
    private val auth = Firebase.auth

    private val _eventos = MutableStateFlow<List<Evento>>(emptyList())
    val eventos: StateFlow<List<Evento>> = _eventos

    init {
        listenToEvents()
    }


    private fun listenToEvents() {
        val user = auth.currentUser ?: return

        db.collection("events")
            .whereEqualTo("userId", user.uid)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    Log.w("Firestore", "Error al escuchar", e)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val lista = snapshot.documents.mapNotNull { doc ->
                        doc.toObject(Evento::class.java)?.copy(id = doc.id)
                    }
                    _eventos.value = lista
                }
            }
    }


    fun agregarEvento(titulo: String, fecha: String, descripcion: String, onSuccess: () -> Unit) {
        val user = auth.currentUser ?: return
        val nuevoEvento = hashMapOf(
            "userId" to user.uid,
            "titulo" to titulo,
            "fecha" to fecha,
            "descripcion" to descripcion
        )
        db.collection("events").add(nuevoEvento)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { Log.e("Firestore", "Error agregando", it) }
    }


    fun actualizarEvento(id: String, titulo: String, fecha: String, descripcion: String, onSuccess: () -> Unit) {
        val updateData = mapOf(
            "titulo" to titulo,
            "fecha" to fecha,
            "descripcion" to descripcion
        )
        db.collection("events").document(id).update(updateData)
            .addOnSuccessListener { onSuccess() }
    }


    fun eliminarEvento(id: String) {
        db.collection("events").document(id).delete()
    }
}
