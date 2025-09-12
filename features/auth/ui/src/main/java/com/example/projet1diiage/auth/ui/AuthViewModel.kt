package com.example.projet1diiage.auth.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.projet1diiage.auth.data.FakeAuthRepository
import com.example.projet1diiage.auth.domain.AuthError
import com.example.projet1diiage.auth.domain.model.User

class AuthViewModel : ViewModel() {
    var currentUser by mutableStateOf<User?>(null)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set
    var loading by mutableStateOf(false)
        private set

    private val repo = FakeAuthRepository

    fun login(email: String, password: String) {
        loading = true
        errorMessage = null
        val res = repo.login(email.trim(), password)
        loading = false
        res.onSuccess { currentUser = it }
            .onFailure { errorMessage = it.message ?: "Erreur inconnue" }
    }

    // Méthode factice pour que RegisterScreen compile, l’inscription est désactivée
    fun register(
        firstName: String,
        lastName: String,
        email: String,
        password: String,
        confirm: String,
        accepted: Boolean
    ) {
        loading = true
        errorMessage = null
        loading = false
        errorMessage = "L’inscription est désactivée dans cette démo.\n" +
                "Veuillez vous connecter avec : 1@diiage.org / pwd1!, 2@diiage.org / pwd2!, 3@diiage.org / pwd3!"
    }


    fun logout() {
        currentUser = null
        errorMessage = null
    }
}
