package com.example.santheconnects.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

data class BottomNavItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val label: String
)

@Composable
fun BottomNavBar(
    navController: NavController
) {

    val items = listOf(

        BottomNavItem(
            "home",
            Icons.Default.Home,
            "Home"
        ),

        BottomNavItem(
            "map",
            Icons.Default.Map,
            "Map"
        ),

        BottomNavItem(
            "saved",
            Icons.Default.Favorite,
            "Saved"
        ),

        BottomNavItem(
            "profile",
            Icons.Default.Person,
            "Profile"
        )
    )

    val navBackStackEntry =
        navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry.value?.destination?.route

    NavigationBar(
        tonalElevation = 10.dp
    ) {

        items.forEach { item ->

            NavigationBarItem(

                selected =
                    currentRoute == item.route,

                onClick = {

                    navController.navigate(item.route) {

                        popUpTo(
                            navController.graph.startDestinationId
                        )

                        launchSingleTop = true
                    }
                },

                icon = {

                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label
                    )
                },

                label = {

                    Text(item.label)
                }
            )
        }
    }
}