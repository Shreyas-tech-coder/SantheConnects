package com.example.santheconnects.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun NotificationScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Notifications",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        listOf(
            "🔥 New food stalls added near VV Puram",
            "🌸 Flower market opens at 6 AM tomorrow",
            "⭐ KR Market trending this week",
            "🥕 Organic farmer vendors nearby"
        ).forEach { notification ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
            ) {

                Text(
                    text = notification,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}