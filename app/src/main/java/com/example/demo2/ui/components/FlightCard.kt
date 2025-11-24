package com.example.demo2.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demo2.ui.screens.FlightResult

@Composable
fun FlightCard(flight: FlightResult) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ){
            Text("Flight: ${flight.flightNumber}", style = MaterialTheme.typography.titleMedium)
            Text("Status: ${flight.flightStatus}")
            Text("From: ${flight.departure}")
            Text("To: ${flight.arrival}")
        }
    }
}