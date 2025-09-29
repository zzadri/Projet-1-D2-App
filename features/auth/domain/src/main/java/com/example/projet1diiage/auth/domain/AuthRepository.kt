package com.example.projet1diiage.auth.domain

import com.example.projet1diiage.auth.domain.model.User

interface AuthRepository {
    fun login(email: String, password: String): Result<User>
    fun register(firstName: String, lastName: String, email: String, password: String): Result<User>
    fun isValidDiiageEmail(email: String): Boolean = email.endsWith("@diiage.org", ignoreCase = true)
}
