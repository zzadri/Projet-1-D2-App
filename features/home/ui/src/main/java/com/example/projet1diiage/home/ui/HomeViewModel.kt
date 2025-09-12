package com.example.projet1diiage.home.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.projet1diiage.reservation.domain.model.Reservation
import com.example.projet1diiage.reservation.data.FakeReservationRepository

class HomeViewModel : ViewModel() {
    var upcoming by mutableStateOf<List<Reservation>>(emptyList())
        private set
    var history by mutableStateOf<List<Reservation>>(emptyList())
        private set

    private val repo = FakeReservationRepository

    fun load(email: String) {
        upcoming = repo.upcomingForUser(email)
        history = repo.historyForUser(email)
    }
}
