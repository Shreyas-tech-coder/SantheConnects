package com.example.santheconnects.ui.screens

import androidx.compose.runtime.mutableStateListOf
import com.example.santheconnects.data.model.Vendor

object SavedVendorManager {

    val savedVendors =
        mutableStateListOf<Vendor>()
}