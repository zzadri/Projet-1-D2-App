package com.example.projet1diiage.home.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projet1diiage.auth.domain.model.User

@Composable
fun AccountScreen(user: User, onLogout: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Avatar
        Box(
            modifier = Modifier.size(100.dp).clip(CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = user.firstName.first().toString() + user.lastName.first().toString(),
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
            )
        }

        Text("${user.firstName} ${user.lastName}", style = MaterialTheme.typography.titleLarge)
        Text(user.email, style = MaterialTheme.typography.bodyMedium)
        Text("Rôle : ${user.role}", style = MaterialTheme.typography.bodyMedium)
        Text("Promotion : ${user.promotion}", style = MaterialTheme.typography.bodyMedium)
        Text("Téléphone : ${user.phone}", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.height(32.dp))
        Button(onClick = onLogout) {
            Text("Se déconnecter")
        }
    }
}
