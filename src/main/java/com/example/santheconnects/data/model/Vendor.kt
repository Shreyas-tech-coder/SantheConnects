package com.example.santheconnects.data.model

data class Vendor(

    val id: Int,

    val name: String,

    val kannadaName: String = "",

    val category: String,

    val kannadaCategory: String = "",

    val description: String,

    val kannadaDescription: String = "",

    val distance: String,

    val rating: Double,

    val latitude: Double,

    val longitude: Double,

    val isOpen: Boolean,

    val tag: String,

    val kannadaTag: String = ""
)