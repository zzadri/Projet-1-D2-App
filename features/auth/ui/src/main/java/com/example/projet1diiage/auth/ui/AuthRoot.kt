package com.example.projet1diiage.auth.ui

import androidx.compose.runtime.*
import com.example.projet1diiage.home.ui.HomeRoot

@Composable
fun AuthRoot() {
    val vm = remember { AuthViewModel() }

    // Si connecté → Home, sinon → Login
    vm.currentUser?.let { user ->
        HomeRoot(
            user = user,
            onLogout = { vm.logout() } // retour à l’écran de login
        )
        return
    }

    LoginScreen(vm = vm)
}
