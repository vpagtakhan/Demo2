package com.example.demo2.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.demo2.ui.components.AnimatedResultsList
import com.example.demo2.ui.components.ShimmerFlightList
import com.example.demo2.ui.components.DatePickerDialog
import com.example.demo2.ui.components.EmptyState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class FlightResult(
    val flightNumber: String,
    val flightStatus: String,
    val departure: String,
    val arrival: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlightSearchScreen(modifier: Modifier = Modifier) {

    var isLoading by remember { mutableStateOf(false) }
    var results by remember { mutableStateOf<List<FlightResult>>(emptyList()) }

    var selectedDate by remember { mutableStateOf<String?>(null) }
    var isDatePickerOpen by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ){

        Button(
            onClick = { isDatePickerOpen = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = selectedDate ?: "Select Date")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (selectedDate == null) return@Button // will not search if there is no date

                isLoading = true
                results = emptyList()

                scope.launch {
                    delay(1500)
                    results = mockFlightsforDate(selectedDate!!)
                    isLoading = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search Flights")
        }

        Spacer(modifier = Modifier.height(20.dp))

        when {
            isLoading -> ShimmerFlightList()
            results.isNotEmpty() -> AnimatedResultsList(results)
            !isLoading && selectedDate != null -> EmptyState()
        }
    }

    if(isDatePickerOpen) {
        DatePickerDialog(
            onDateSelected = { selectedDate = it },
            onDismiss = { isDatePickerOpen = false }
        )
    }
}

fun mockFlightsforDate(date: String): List<FlightResult> {
    return when (date) {
        "2025-11-24" -> listOf(
            FlightResult("AC 123", "Delayed", "Winnipeg", "Calgary"),
            FlightResult("WS 456", "Airborne", "Toronto", "New York")
        )
        "2025-11-23" -> listOf(
            FlightResult("PAL 789", "Landed", "Vancouver", "Philippines")
        )
        else -> emptyList()
    }
}