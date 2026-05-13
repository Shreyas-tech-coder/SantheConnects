package com.example.santheconnects.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.santheconnects.data.sample.vendorList
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.MainPurple

@Composable
fun SearchScreen(

    navController: NavController,

    languageViewModel: LanguageViewModel
) {

    var searchText by remember {
        mutableStateOf("")
    }

    val filteredVendors = vendorList.filter {

        it.name.contains(
            searchText,
            ignoreCase = true
        ) ||

                it.category.contains(
                    searchText,
                    ignoreCase = true
                )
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
            text =
                if (languageViewModel.isKannada)
                    "ಅಂಗಡಿಗಳನ್ನು ಹುಡುಕಿ"
                else
                    "Search Vendors",

            style = MaterialTheme.typography.headlineMedium,

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchText,

            onValueChange = {
                searchText = it
            },

            modifier = Modifier.fillMaxWidth(),

            placeholder = {

                Text(

                    if (languageViewModel.isKannada)
                        "ಮಾರುಕಟ್ಟೆ ಹುಡುಕಿ..."
                    else
                        "Search markets..."
                )
            },

            shape = RoundedCornerShape(20.dp),

            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(

            columns = GridCells.Fixed(2),

            horizontalArrangement =
                Arrangement.spacedBy(14.dp),

            verticalArrangement =
                Arrangement.spacedBy(14.dp),

            contentPadding =
                PaddingValues(bottom = 100.dp)
        ) {

            items(filteredVendors) { vendor ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(170.dp)
                        .clickable {

                            navController.navigate(
                                "details/${vendor.id}"
                            )
                        },

                    shape = RoundedCornerShape(24.dp)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp)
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
                                MaterialTheme.typography.titleMedium,

                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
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

                        Spacer(
                            modifier = Modifier.height(12.dp)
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
                }
            }
        }
    }
}