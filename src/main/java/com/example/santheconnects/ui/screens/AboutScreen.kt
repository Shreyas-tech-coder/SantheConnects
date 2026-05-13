package com.example.santheconnects.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "About SantheConnect",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text =
                "SantheConnect is a smart Android application designed to help users discover Bangalore’s local markets, street vendors, flower bazaars, and traditional santhe locations."
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text =
                "Built using Kotlin and Jetpack Compose with features like search, sorting, maps integration, dark mode, vendor discovery, and responsive UI."
        )
    }
}