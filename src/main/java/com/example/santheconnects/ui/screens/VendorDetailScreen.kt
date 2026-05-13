package com.example.santheconnects.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.santheconnects.data.model.Vendor
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.MainPurple

@Composable
fun VendorDetailScreen(

    vendor: Vendor,

    languageViewModel: LanguageViewModel,

    onDirectionsClick: (Double, Double) -> Unit

) {

    var review by remember {
        mutableStateOf("")
    }

    var sentiment by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement =
            Arrangement.spacedBy(16.dp)
    ) {

        Card(
            shape = RoundedCornerShape(24.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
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

                    fontSize = 30.sp,

                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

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

                Spacer(modifier = Modifier.height(12.dp))

                Text(

                    text =
                        if (
                            languageViewModel.isKannada &&
                            vendor.kannadaDescription.isNotEmpty()
                        )
                            vendor.kannadaDescription
                        else
                            vendor.description
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "⭐ Rating: ${vendor.rating}",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                AssistChip(
                    onClick = {},

                    label = {

                        Text(

                            if (vendor.isOpen) {

                                if (languageViewModel.isKannada)
                                    "🟢 ತೆರೆಯಲಾಗಿದೆ"
                                else
                                    "🟢 Currently Open"

                            } else {

                                if (languageViewModel.isKannada)
                                    "🔴 ಮುಚ್ಚಲಾಗಿದೆ"
                                else
                                    "🔴 Currently Closed"
                            }
                        )
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {

                        onDirectionsClick(
                            vendor.latitude,
                            vendor.longitude
                        )
                    },

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(14.dp)
                ) {

                    Text(

                        if (languageViewModel.isKannada)
                            "ದಿಕ್ಕುಗಳನ್ನು ತೆರೆಯಿರಿ"
                        else
                            "Open Directions"
                    )
                }
            }
        }

        Text(

            text =
                if (languageViewModel.isKannada)
                    "ಅಭಿಪ್ರಾಯ ಬರೆಯಿರಿ"
                else
                    "Leave Review",

            style = MaterialTheme.typography.titleLarge,

            fontWeight = FontWeight.Bold
        )

        OutlinedTextField(
            value = review,

            onValueChange = {
                review = it
            },

            modifier = Modifier.fillMaxWidth(),

            label = {

                Text(

                    if (languageViewModel.isKannada)
                        "ನಿಮ್ಮ ಅಭಿಪ್ರಾಯ ಬರೆಯಿರಿ"
                    else
                        "Write your review"
                )
            },

            shape = RoundedCornerShape(16.dp)
        )

        Button(
            onClick = {

                val positiveWords = listOf(
                    "good",
                    "great",
                    "best",
                    "awesome",
                    "nice",
                    "fresh",
                    "fast"
                )

                val negativeWords = listOf(
                    "bad",
                    "worst",
                    "slow",
                    "dirty",
                    "poor"
                )

                sentiment = when {

                    positiveWords.any {
                        review.contains(
                            it,
                            ignoreCase = true
                        )
                    } -> {

                        if (languageViewModel.isKannada)
                            "ಧನಾತ್ಮಕ ವಿಮರ್ಶೆ 😊"
                        else
                            "Positive Review 😊"
                    }

                    negativeWords.any {
                        review.contains(
                            it,
                            ignoreCase = true
                        )
                    } -> {

                        if (languageViewModel.isKannada)
                            "ಋಣಾತ್ಮಕ ವಿಮರ್ಶೆ 😟"
                        else
                            "Negative Review 😟"
                    }

                    else -> {

                        if (languageViewModel.isKannada)
                            "ತಟಸ್ಥ ವಿಮರ್ಶೆ 😐"
                        else
                            "Neutral Review 😐"
                    }
                }
            },

            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),

            shape = RoundedCornerShape(16.dp)
        ) {

            Text(

                if (languageViewModel.isKannada)
                    "ವಿಶ್ಲೇಷಿಸಿ"
                else
                    "Analyze Review"
            )
        }

        if (sentiment.isNotEmpty()) {

            Card(
                colors = CardDefaults.cardColors(
                    containerColor =
                        MaterialTheme.colorScheme.primaryContainer
                )
            ) {

                Text(
                    text = sentiment,

                    modifier = Modifier.padding(16.dp),

                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}