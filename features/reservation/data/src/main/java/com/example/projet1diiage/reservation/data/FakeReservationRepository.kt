package com.example.projet1diiage.reservation.data

import com.example.projet1diiage.reservation.domain.ReservationRepository
import com.example.projet1diiage.reservation.domain.model.Reservation
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

object FakeReservationRepository : ReservationRepository {

    override fun upcomingForUser(email: String): List<Reservation> {
        val today = LocalDate.now()
        return listOf(
            Reservation("u1", "Space 24",
                LocalDateTime.of(today, LocalTime.of(9, 0)),
                LocalDateTime.of(today, LocalTime.of(10, 0))),
            Reservation("u2", "Space 24",
                LocalDateTime.of(today, LocalTime.of(10, 0)),
                LocalDateTime.of(today, LocalTime.of(11, 0))),
            Reservation("u3", "Space 24",
                LocalDateTime.of(today, LocalTime.of(11, 0)),
                LocalDateTime.of(today, LocalTime.of(12, 0)))
        )
    }

    override fun historyForUser(email: String): List<Reservation> {
        val d = LocalDate.of(2025, 5, 24)
        return listOf(
            Reservation("h1", "Space 24",
                LocalDateTime.of(d, LocalTime.of(9, 0)),
                LocalDateTime.of(d, LocalTime.of(10, 0))),
            Reservation("h2", "Space 24",
                LocalDateTime.of(d, LocalTime.of(10, 0)),
                LocalDateTime.of(d, LocalTime.of(11, 0))),
            Reservation("h3", "Space 24",
                LocalDateTime.of(d, LocalTime.of(11, 0)),
                LocalDateTime.of(d, LocalTime.of(12, 0)))
        )
    }
}
