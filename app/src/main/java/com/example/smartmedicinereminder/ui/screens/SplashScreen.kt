package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.R

@Composable
fun SplashScreen() {

    val gradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFD6E9FF),
            Color.White
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "💊",
                style = MaterialTheme.typography.displayLarge
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Text(
                text = "PillPal",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = "Because every dose matters.",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(
                modifier = Modifier.height(32.dp)
            )

            Text(
                text = "Preparing your reminders...",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            CircularProgressIndicator()
        }
    }
}