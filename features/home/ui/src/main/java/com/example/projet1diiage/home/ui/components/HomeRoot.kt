package com.example.projet1diiage.home.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.projet1diiage.auth.domain.model.User
import com.example.projet1diiage.home.ui.components.*
import com.example.projet1diiage.reservation.domain.model.Reservation
import com.example.projet1diiage.reservation.data.FakeReservationRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRoot(user: User, onLogout: () -> Unit) {
    var current by remember { mutableStateOf(BottomDest.Home) }
    val upcoming by remember { mutableStateOf(FakeReservationRepository.upcomingForUser(user.email)) }
    val history by remember { mutableStateOf(FakeReservationRepository.historyForUser(user.email)) }

    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text(current.label) }) },
        bottomBar = { BottomBar(current = current, onSelect = { current = it }) }
    ) { padding ->
        when (current) {
            BottomDest.Home -> HomeContent(Modifier.padding(padding), user, upcoming, history)
            BottomDest.Account -> AccountScreen(user = user, onLogout = onLogout)
            else -> Placeholder(Modifier.padding(padding), current.label)
        }
    }
}

@Composable
private fun HomeContent(
    modifier: Modifier,
    user: User,
    upcoming: List<Reservation>,
    history: List<Reservation>
) {
    Column(
        modifier = modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        ProfileCard(
            fullName = "${user.firstName} ${user.lastName}",
            subtitle = user.role,
            modifier = Modifier.fillMaxWidth()
        )
        UpcomingList(upcoming, modifier = Modifier.fillMaxWidth())
        HistoryList(history, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(24.dp))
    }
}

@Composable private fun Placeholder(modifier: Modifier, title: String) {
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(title) }
}
