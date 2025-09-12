package com.example.projet1diiage.home.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.projet1diiage.reservation.domain.model.Reservation
import java.time.format.DateTimeFormatter

private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm")
private val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

@Composable
fun SectionCard(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(modifier) {
        Surface(
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            color = MaterialTheme.colorScheme.primary
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
        Surface(
            shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp),
            tonalElevation = 1.dp
        ) {
            Column(Modifier.fillMaxWidth().padding(16.dp), content = content)
        }
    }
}

@Composable
fun UpcomingList(items: List<Reservation>, modifier: Modifier = Modifier) {
    SectionCard(title = "Room reserve", modifier = modifier) {
        items.forEachIndexed { index, r ->
            ReservationRowLeft(r)
            if (index != items.lastIndex) Divider(Modifier.padding(vertical = 8.dp))
        }
    }
}

@Composable
fun HistoryList(items: List<Reservation>, modifier: Modifier = Modifier) {
    SectionCard(title = "History", modifier = modifier) {
        items.forEachIndexed { index, r ->
            ReservationRowRight(r)
            if (index != items.lastIndex) Divider(Modifier.padding(vertical = 8.dp))
        }
    }
}

@Composable
private fun ReservationRowLeft(r: Reservation) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Icon(imageVector = Icons.Filled.CalendarMonth, contentDescription = null)
        Column(Modifier.weight(1f)) {
            Text(r.spaceName, style = MaterialTheme.typography.titleMedium)
            Text(
                "${r.start.format(timeFormatter)} - ${r.end.format(timeFormatter)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ReservationRowRight(r: Reservation) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Icon(imageVector = Icons.Filled.CalendarMonth, contentDescription = null)
        Column(Modifier.weight(1f)) {
            Text(r.spaceName, style = MaterialTheme.typography.titleMedium)
            Text(
                "${r.start.format(timeFormatter)} - ${r.end.format(timeFormatter)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Text(r.start.toLocalDate().format(dateFormatter), style = MaterialTheme.typography.bodyMedium)
    }
}
