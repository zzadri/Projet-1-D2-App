package com.example.projet1diiage

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.projet1diiage.ui.theme.Projet1DIIAGETheme
import com.example.projet1diiage.auth.ui.AuthRoot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Projet1DIIAGETheme {
                Scaffold { padding ->
                    Box(Modifier.padding(padding)) {
                        AppEntry()
                    }
                }
            }
        }
    }
}

@Composable
private fun AppEntry() {
    AuthRoot()
}
