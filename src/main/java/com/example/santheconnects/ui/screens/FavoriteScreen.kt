package com.example.santheconnects.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.santheconnects.data.sample.vendorList
import com.example.santheconnects.ui.theme.LanguageViewModel

@Composable
fun FavoriteScreen(

    languageViewModel: LanguageViewModel,

    onVendorClick: (Int) -> Unit,

    onLocationClick: (Double, Double) -> Unit
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                MaterialTheme.colorScheme.background
            )
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(14.dp),

        contentPadding =
            PaddingValues(bottom = 90.dp)
    ) {

        item {

            Text(
                text =
                    if (languageViewModel.isKannada)
                        "ಮೆಚ್ಚಿನ ಅಂಗಡಿಗಳು"
                    else
                        "Favorite Vendors",

                style =
                    MaterialTheme.typography.headlineMedium,

                fontWeight = FontWeight.Bold
            )
        }

        items(vendorList) { vendor ->

            VendorCard(

                vendor = vendor,

                languageViewModel = languageViewModel,

                onVendorClick = {
                    onVendorClick(vendor.id)
                },

                onLocationClick = {
                    onLocationClick(
                        vendor.latitude,
                        vendor.longitude
                    )
                }
            )
        }
    }
}