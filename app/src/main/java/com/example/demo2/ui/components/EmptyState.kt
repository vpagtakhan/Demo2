package com.example.demo2.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.ui.Modifier

@Composable
fun EmptyState() {
    AnimatedVisibility(
        visible = true,
        enter = fadeIn(animationSpec = tween(600)) +
                slideInVertically(tween(600)) { it/2 }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth().padding(top = 50.dp)
        ){
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "No Flights were found.",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = "Try adjusting your search.",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}