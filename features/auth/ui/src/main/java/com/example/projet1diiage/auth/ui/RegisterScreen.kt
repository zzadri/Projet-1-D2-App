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
fun RegisterScreen(
    vm: AuthViewModel,
    onNavigateToLogin: () -> Unit
) {
    var firstName by remember { mutableStateOf("") }
    var lastName  by remember { mutableStateOf("") }
    var email     by remember { mutableStateOf("") }
    var password  by remember { mutableStateOf("") }
    var confirm   by remember { mutableStateOf("") }
    var accepted  by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Création de compte", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = firstName,
            onValueChange = { firstName = it },
            label = { Text("Prénom") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = lastName,
            onValueChange = { lastName = it },
            label = { Text("Nom") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email (@diiage.org)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        PasswordField(
            value = password,
            onValueChange = { password = it },
            label = "Mot de passe",
            modifier = Modifier.fillMaxWidth()
        )
        PasswordField(
            value = confirm,
            onValueChange = { confirm = it },
            label = "Confirmer le mot de passe",
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = accepted, onCheckedChange = { accepted = it })
            Spacer(Modifier.width(8.dp))
            Text("En créant un compte, j’accepte les conditions d’utilisation.")
        }

        if (vm.errorMessage != null) {
            Text(vm.errorMessage!!, color = MaterialTheme.colorScheme.error)
        }

        Button(
            onClick = { vm.register(firstName, lastName, email, password, confirm, accepted) },
            enabled = !vm.loading,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) { Text("S’inscrire") }

        TextButton(onClick = onNavigateToLogin) {
            Text("J’ai déjà un compte, me connecter")
        }
    }
}
