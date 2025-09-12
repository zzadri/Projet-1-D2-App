package com.example.projet1diiage.reservation.domain.model

import java.time.LocalDateTime

data class Reservation(
    val id: String,
    val spaceName: String,
    val start: LocalDateTime,
    val end: LocalDateTime
)
