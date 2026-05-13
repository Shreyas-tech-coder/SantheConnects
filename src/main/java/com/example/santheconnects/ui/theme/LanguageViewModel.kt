package com.example.santheconnects.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class LanguageViewModel : ViewModel() {

    var isKannada by mutableStateOf(false)

    fun toggleLanguage() {

        isKannada = !isKannada
    }
}