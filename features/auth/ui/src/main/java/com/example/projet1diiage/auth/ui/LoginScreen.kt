package com.example.projet1diiage.auth.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.projet1diiage.auth.ui.components.PasswordField

@Composable
fun LoginScreen(
    vm: AuthViewModel
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Connexion", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email (@diiage.org)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth()
        )

        PasswordField(
            value = password,
            onValueChange = { password = it },
            label = "Mot de passe",
            modifier = Modifier.fillMaxWidth()
        )

        if (vm.errorMessage != null) {
            Text(vm.errorMessage!!, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = { vm.login(email, password) },
            enabled = !vm.loading,
            modifier = Modifier.fillMaxWidth().height(48.dp)
        ) { Text("Se connecter") }

        Spacer(Modifier.height(8.dp))
        Text(
            "Comptes disponibles : 1@diiage.org / pwd1!, 2@diiage.org / pwd2!, 3@diiage.org / pwd3!",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
