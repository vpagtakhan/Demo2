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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimatedResultsList(results: List<FlightResult>) {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(animationSpec = tween(600)) +
                slideInVertically(animationSpec = tween(600)){ it / 2 }
    ) {
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)){
            items(results) {flight ->
                FlightCard(flight)
            }
        }
    }
}