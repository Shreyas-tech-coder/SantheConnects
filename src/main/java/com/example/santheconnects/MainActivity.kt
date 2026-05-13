package com.example.santheconnects

import com.example.santheconnects.navigation.AppNavigation
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.santheconnects.ui.theme.LanguageViewModel
import com.example.santheconnects.ui.theme.SantheConnectsTheme
import com.example.santheconnects.ui.theme.ThemeViewModel

class MainActivity : ComponentActivity() {

    private val themeViewModel: ThemeViewModel by viewModels()

    private val languageViewModel: LanguageViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            SantheConnectsTheme(
                darkTheme = themeViewModel.isDarkTheme
            ) {

                AppNavigation(
                    themeViewModel = themeViewModel,
                    languageViewModel = languageViewModel
                )
            }
        }
    }
}