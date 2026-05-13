package com.example.santheconnects.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.santheconnects.data.sample.vendorList
import com.example.santheconnects.ui.components.BottomNavBar
import com.example.santheconnects.ui.screens.AboutScreen
import com.example.santheconnects.ui.screens.HomeScreen
import com.example.santheconnects.ui.screens.LoginScreen
import com.example.santheconnects.ui.screens.MapScreen
import com.example.santheconnects.ui.screens.NotificationScreen
import com.example.santheconnects.ui.screens.ProfileScreen
import com.example.santheconnects.ui.screens.SavedVendorsScreen
import com.example.santheconnects.ui.screens.SearchScreen
import com.example.santheconnects.ui.screens.SettingsScreen
import com.example.santheconnects.ui.screens.SplashScreen
import com.example.santheconnects.ui.screens.VendorDetailScreen
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.ThemeViewModel

@Composable
fun AppNavigation(

    themeViewModel: ThemeViewModel,

    languageViewModel: LanguageViewModel
) {

    val navController = rememberNavController()

    val context = LocalContext.current

    val currentRoute =
        navController.currentBackStackEntryAsState()
            .value?.destination?.route

    Scaffold(

        bottomBar = {

            if (
                currentRoute == "home" ||
                currentRoute == "map" ||
                currentRoute == "saved" ||
                currentRoute == "profile"
            ) {

                BottomNavBar(
                    navController = navController
                )
            }
        }

    ) { paddingValues ->

        NavHost(

            navController = navController,

            startDestination = "splash",

            modifier = Modifier.padding(paddingValues)
        ) {

            composable("splash") {

                SplashScreen(
                    navController = navController
                )
            }

            composable("login") {

                LoginScreen(
                    navController = navController
                )
            }

            composable("home") {

                HomeScreen(

                    languageViewModel = languageViewModel,

                    onVendorClick = { vendorId ->

                        navController.navigate(
                            "details/$vendorId"
                        )
                    },

                    onLocationClick = { lat, lng ->

                        val uri = Uri.parse(
                            "google.navigation:q=$lat,$lng"
                        )

                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            uri
                        )

                        intent.setPackage(
                            "com.google.android.apps.maps"
                        )

                        context.startActivity(intent)
                    },

                    onSearchClick = {

                        navController.navigate("search")
                    }
                )
            }

            composable("search") {

                SearchScreen(
                    navController = navController,
                    languageViewModel = languageViewModel
                )
            }

            composable("saved") {

                SavedVendorsScreen(
                    languageViewModel = languageViewModel,
                    navController = navController
                )
            }

            composable("map") {

                MapScreen()
            }

            composable("profile") {

                ProfileScreen(
                    navController = navController
                )
            }

            composable("settings") {

                SettingsScreen(
                    themeViewModel = themeViewModel,
                    languageViewModel = languageViewModel
                )
            }

            composable("notifications") {

                NotificationScreen()
            }

            composable("about") {

                AboutScreen()
            }

            composable(
                route = "details/{vendorId}"
            ) { backStackEntry ->

                val vendorId =
                    backStackEntry.arguments
                        ?.getString("vendorId")
                        ?.toIntOrNull()

                val vendor = vendorList.find {
                    it.id == vendorId
                }

                vendor?.let {

                    VendorDetailScreen(

                        vendor = it,

                        languageViewModel = languageViewModel,

                        onDirectionsClick = { lat, lng ->

                            val uri = Uri.parse(
                                "google.navigation:q=$lat,$lng"
                            )

                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                uri
                            )

                            intent.setPackage(
                                "com.google.android.apps.maps"
                            )

                            context.startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}