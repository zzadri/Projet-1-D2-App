package com.example.projet1diiage.auth.domain

sealed class AuthError(message: String): Throwable(message) {
    data object InvalidEmailDomain: AuthError("L'adresse email doit se terminer par @diiage.org.")
    data object WrongCredentials: AuthError("Identifiants incorrects.")
    data object EmailAlreadyUsed: AuthError("Cette adresse email est déjà utilisée.")
    data object TermsNotAccepted: AuthError("Veuillez accepter les conditions.")
    data class Validation(val reason: String): AuthError(reason)
}
