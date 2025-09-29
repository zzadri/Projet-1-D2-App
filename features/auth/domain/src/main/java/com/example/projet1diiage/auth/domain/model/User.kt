package com.example.projet1diiage.auth.domain.model

data class User(
    val firstName: String,
    val lastName: String,
    val email: String,
    val role: String,
    val promotion: String,
    val phone: String,
    val avatarUrl: String? = null
)
