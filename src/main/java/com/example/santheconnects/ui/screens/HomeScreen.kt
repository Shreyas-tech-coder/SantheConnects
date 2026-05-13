package com.example.santheconnects.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.santheconnects.data.model.Vendor
import com.example.santheconnects.data.sample.vendorList
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.MainPurple
import com.example.santheconnects.ui.screens.SavedVendorManager

@Composable
fun HomeScreen(

    languageViewModel: LanguageViewModel,

    onVendorClick: (Int) -> Unit,

    onLocationClick: (Double, Double) -> Unit,

    onSearchClick: () -> Unit
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    var selectedSort by remember {
        mutableStateOf("Highest Rated")
    }

    var selectedCategory by remember {
        mutableStateOf("All")
    }

    val filteredVendors = vendorList

        .filter {

            selectedCategory == "All" ||

                    it.category.contains(
                        selectedCategory,
                        ignoreCase = true
                    )
        }

        .sortedByDescending {

            when (selectedSort) {

                "Highest Rated" -> it.rating

                "Open Now" -> if (it.isOpen) 1.0 else 0.0

                else -> it.rating
            }
        }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement =
            Arrangement.spacedBy(14.dp),

        contentPadding =
            PaddingValues(bottom = 90.dp)
    ) {

        item {

            Card(
                shape = RoundedCornerShape(28.dp),

                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.surfaceVariant
                )
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),

                    horizontalArrangement =
                        Arrangement.SpaceBetween,

                    verticalAlignment =
                        Alignment.CenterVertically
                ) {

                    Column {

                        Text(
                            text =
                                if (languageViewModel.isKannada)
                                    "ಮತ್ತೆ ಸ್ವಾಗತ 👋"
                                else
                                    "Welcome Back 👋",

                            style =
                                MaterialTheme.typography.headlineSmall,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text =
                                if (languageViewModel.isKannada)
                                    "ಬೆಂಗಳೂರು ಮಾರುಕಟ್ಟೆಗಳನ್ನು ಅನ್ವೇಷಿಸಿ"
                                else
                                    "Explore Bangalore Markets"
                        )
                    }

                    Row {

                        IconButton(
                            onClick = {
                                onSearchClick()
                            }
                        ) {

                            Icon(
                                imageVector =
                                    Icons.Default.Search,

                                contentDescription =
                                    "Search"
                            )
                        }

                        Box {

                            IconButton(
                                onClick = {
                                    expanded = true
                                }
                            ) {

                                Icon(
                                    imageVector =
                                        Icons.Default.MoreVert,

                                    contentDescription =
                                        "Sort"
                                )
                            }

                            DropdownMenu(
                                expanded = expanded,

                                onDismissRequest = {
                                    expanded = false
                                }
                            ) {

                                DropdownMenuItem(
                                    text = {
                                        Text("Highest Rated")
                                    },

                                    onClick = {
                                        selectedSort =
                                            "Highest Rated"

                                        expanded = false
                                    }
                                )

                                DropdownMenuItem(
                                    text = {
                                        Text("Open Now")
                                    },

                                    onClick = {
                                        selectedSort =
                                            "Open Now"

                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }

        item {

            LazyRow(
                horizontalArrangement =
                    Arrangement.spacedBy(10.dp)
            ) {

                items(
                    listOf(
                        "All",
                        "Street Food",
                        "Market",
                        "Flower",
                        "Farm"
                    )
                ) { category ->

                    FilterChip(

                        selected =
                            selectedCategory == category,

                        onClick = {
                            selectedCategory = category
                        },

                        label = {
                            Text(category)
                        },

                        colors =
                            FilterChipDefaults
                                .filterChipColors(

                                    selectedContainerColor =
                                        MainPurple
                                )
                    )
                }
            }
        }

        items(filteredVendors) { vendor ->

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

@Composable
fun VendorCard(

    vendor: Vendor,

    languageViewModel: LanguageViewModel,

    onVendorClick: () -> Unit,

    onLocationClick: () -> Unit
) {

    var isFavorite by remember {
        mutableStateOf(
            SavedVendorManager.savedVendors.contains(vendor)
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),

        shape = RoundedCornerShape(28.dp),

        elevation =
            CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween,

                verticalAlignment =
                    Alignment.CenterVertically
            ) {

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(

                        text =
                            if (
                                languageViewModel.isKannada &&
                                vendor.kannadaName.isNotEmpty()
                            )
                                vendor.kannadaName
                            else
                                vendor.name,

                        style =
                            MaterialTheme.typography.titleLarge,

                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Text(

                        text =
                            if (
                                languageViewModel.isKannada &&
                                vendor.kannadaCategory.isNotEmpty()
                            )
                                vendor.kannadaCategory
                            else
                                vendor.category,

                        color = MainPurple
                    )
                }

                Row {

                    IconButton(
                        onClick = {

                            isFavorite = !isFavorite

                            if (isFavorite) {

                                if (!SavedVendorManager.savedVendors.contains(vendor)) {

                                    SavedVendorManager.savedVendors.add(vendor)
                                }

                            } else {

                                SavedVendorManager.savedVendors.remove(vendor)
                            }
                        }
                    ) {

                        Icon(
                            imageVector =

                                if (isFavorite)
                                    Icons.Default.Favorite
                                else
                                    Icons.Outlined.FavoriteBorder,

                            contentDescription =
                                "Favorite"
                        )
                    }

                    IconButton(
                        onClick = {
                            onLocationClick()
                        }
                    ) {

                        Icon(
                            imageVector =
                                Icons.Default.LocationOn,

                            contentDescription =
                                "Location"
                        )
                    }
                }
            }

            Spacer(
                modifier = Modifier.height(16.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Text(
                    text = "⭐ ${vendor.rating}"
                )

                Text(

                    text =

                        if (vendor.isOpen) {

                            if (languageViewModel.isKannada)
                                "🟢 ತೆರೆಯಲಾಗಿದೆ"
                            else
                                "🟢 Open"

                        } else {

                            if (languageViewModel.isKannada)
                                "🔴 ಮುಚ್ಚಲಾಗಿದೆ"
                            else
                                "🔴 Closed"
                        }
                )
            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Button(
                onClick = {
                    onVendorClick()
                },

                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(18.dp)
            ) {

                Text(
                    text =
                        if (languageViewModel.isKannada)
                            "ವಿವರ ನೋಡಿ"
                        else
                            "View Details"
                )
            }
        }
    }
}