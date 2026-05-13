package com.example.santheconnects.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.ThemeViewModel

@Composable
fun SettingsScreen(
    themeViewModel: ThemeViewModel,
    languageViewModel: LanguageViewModel
) {

    var notificationsEnabled by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .padding(16.dp)
    ) {

        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        SettingsItem(
            title = "Dark Mode",
            icon = Icons.Default.DarkMode
        ) {

            Switch(
                checked = themeViewModel.isDarkTheme,
                onCheckedChange = {
                    themeViewModel.toggleTheme()
                }
            )
        }

        SettingsItem(
            title = "Notifications",
            icon = Icons.Default.Notifications
        ) {

            Switch(
                checked = notificationsEnabled,
                onCheckedChange = {
                    notificationsEnabled = it
                }
            )
        }

        SettingsItem(
            title = "Language",
            icon = Icons.Default.Language
        ) {

            Button(
                onClick = {
                    languageViewModel.toggleLanguage()
                },

                shape = RoundedCornerShape(14.dp)
            ) {

                Text(
                    if (languageViewModel.isKannada)
                        "ಕನ್ನಡ"
                    else
                        "English"
                )
            }
        }

        SettingsItem(
            title = "Privacy & Security",
            icon = Icons.Default.Security
        ) {

            Text("Standard")
        }

        SettingsItem(
            title = "App Version",
            icon = Icons.Default.Info
        ) {

            Text("v1.0")
        }
    }
}

@Composable
fun SettingsItem(
    title: String,
    icon: ImageVector,
    trailingContent: @Composable () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),

        shape = RoundedCornerShape(20.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),

            horizontalArrangement =
                Arrangement.SpaceBetween,

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            Row(
                horizontalArrangement =
                    Arrangement.spacedBy(14.dp),

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = icon,
                    contentDescription = title
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium
                )
            }

            trailingContent()
        }
    }
}