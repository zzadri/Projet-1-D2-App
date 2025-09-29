package com.example.projet1diiage.auth.data

import com.example.projet1diiage.auth.domain.AuthError
import com.example.projet1diiage.auth.domain.AuthRepository
import com.example.projet1diiage.auth.domain.model.User

/**
 * Comptes autorisés :
 *  - 1@diiage.org / pwd1!
 *  - 2@diiage.org / pwd2!
 *  - 3@diiage.org / pwd3!
 */
object FakeAuthRepository : AuthRepository {

    private val accounts = mapOf(
        "1@diiage.org" to ("pwd1!" to User("Compte", "Un", "1@diiage.org", role = "Étudiant", promotion = "Promo 2025", phone = "0600000001")),
        "2@diiage.org" to ("pwd2!" to User("Compte", "Deux", "2@diiage.org", role = "Étudiant", promotion = "Promo 2024", phone = "0600000002")),
        "3@diiage.org" to ("pwd3!" to User("Compte", "Trois", "3@diiage.org", role = "Professeur", promotion = "Promo 2023", phone = "0600000003"))
    )

    override fun login(email: String, password: String): Result<User> {
        if (!isValidDiiageEmail(email)) return Result.failure(AuthError.InvalidEmailDomain)
        val entry = accounts[email.lowercase()]
        return if (entry != null && entry.first == password) {
            Result.success(entry.second)
        } else {
            Result.failure(AuthError.WrongCredentials)
        }
    }

    // On laisse register non supporté pour forcer l’usage des comptes 1/2/3
    override fun register(firstName: String, lastName: String, email: String, password: String): Result<User> {
        return Result.failure(AuthError.Validation("L’inscription est désactivée dans cette démo."))
    }
}
