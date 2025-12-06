package com.tecsup.eventplannerapp.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class AuthViewModel : ViewModel() {
    private val auth: FirebaseAuth = Firebase.auth

    private val _authState = MutableStateFlow<Boolean>(auth.currentUser != null)
    val authState: StateFlow<Boolean> = _authState

    private val _errorMsg = MutableStateFlow<String?>(null)
    val errorMsg: StateFlow<String?> = _errorMsg

    fun login(email: String, pass: String, onSuccess: () -> Unit) {
        if (email.isBlank() || pass.isBlank()) {
            _errorMsg.value = "Campos vacíos"
            return
        }
        auth.signInWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                _authState.value = true
                onSuccess()
            }
            .addOnFailureListener { _errorMsg.value = "Error: ${it.message}" }
    }

    fun register(email: String, pass: String, confirmPass: String, onSuccess: () -> Unit) {
        if (pass != confirmPass) {
            _errorMsg.value = "Las contraseñas no coinciden"
            return
        }
        if (email.isBlank() || pass.isBlank()) {
            _errorMsg.value = "Campos vacíos"
            return
        }
        auth.createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                _authState.value = true
                onSuccess()
            }
            .addOnFailureListener { _errorMsg.value = "Error al registrar: ${it.message}" }
    }

    fun signOut() {
        auth.signOut()
        _authState.value = false
    }

    fun clearError() {
        _errorMsg.value = null
    }
}
