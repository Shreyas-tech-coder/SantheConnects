package com.example.santheconnects.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ProfileScreen(
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .padding(16.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.size(110.dp),

            shape = CircleShape
        ) {

            Box(
                modifier = Modifier.fillMaxSize(),

                contentAlignment = Alignment.Center
            ) {

                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Profile",

                    modifier = Modifier.size(52.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Welcome",

            style =
                MaterialTheme.typography.headlineSmall,

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = UserSession.userEmail,

            style =
                MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(30.dp))

        ProfileOptionCard(
            title = "Saved Vendors",

            icon = Icons.Default.Bookmark,

            onClick = {
                navController.navigate("saved")
            }
        )

        ProfileOptionCard(
            title = "Notifications",

            icon = Icons.Default.Notifications,

            onClick = {
                navController.navigate("notifications")
            }
        )

        ProfileOptionCard(
            title = "Settings",

            icon = Icons.Default.Settings,

            onClick = {
                navController.navigate("settings")
            }
        )

        ProfileOptionCard(
            title = "About App",

            icon = Icons.Default.Info,

            onClick = {
                navController.navigate("about")
            }
        )
    }
}

@Composable
fun ProfileOptionCard(

    title: String,

    icon: androidx.compose.ui.graphics.vector.ImageVector,

    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(22.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Icon(
                imageVector = icon,
                contentDescription = title
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = title,

                style =
                    MaterialTheme.typography.titleMedium
            )
        }
    }
}