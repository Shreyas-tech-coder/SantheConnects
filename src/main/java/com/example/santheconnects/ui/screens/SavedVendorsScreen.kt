package com.example.santheconnects.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.santheconnects.ui.theme.LanguageViewModel

@Composable
fun SavedVendorsScreen(

    languageViewModel: LanguageViewModel,

    navController: NavController
) {

    val savedVendors =
        SavedVendorManager.savedVendors

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text =
                if (languageViewModel.isKannada)
                    "ಉಳಿಸಿದ ವ್ಯಾಪಾರಿಗಳು"
                else
                    "Saved Vendors",

            style =
                MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (savedVendors.isEmpty()) {

            Box(
                modifier = Modifier.fillMaxSize(),

                contentAlignment =
                    androidx.compose.ui.Alignment.Center
            ) {

                Text(
                    text =
                        if (languageViewModel.isKannada)
                            "ಯಾವುದೇ ಉಳಿಸಿದ ವ್ಯಾಪಾರಿಗಳು ಇಲ್ಲ"
                        else
                            "No saved vendors yet"
                )
            }

        } else {

            LazyColumn(
                verticalArrangement =
                    Arrangement.spacedBy(14.dp)
            ) {

                items(savedVendors) { vendor ->

                    VendorCard(

                        vendor = vendor,

                        languageViewModel = languageViewModel,

                        onVendorClick = {

                            navController.navigate(
                                "details/${vendor.id}"
                            )
                        },

                        onLocationClick = {

                        }
                    )
                }
            }
        }
    }
}