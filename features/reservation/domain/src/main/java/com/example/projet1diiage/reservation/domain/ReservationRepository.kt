package com.example.projet1diiage.reservation.domain

import com.example.projet1diiage.reservation.domain.model.Reservation

interface ReservationRepository {
    fun upcomingForUser(email: String): List<Reservation>
    fun historyForUser(email: String): List<Reservation>
}
