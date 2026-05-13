package com.example.santheconnects.ui.screens

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class AuthViewModel : ViewModel() {

    private val users = mutableStateListOf<Pair<String, String>>()

    init {
        users.add(Pair("admin@gmail.com", "123456"))
    }

    fun register(email: String, password: String): Boolean {

        val exists = users.any {
            it.first == email
        }

        return if (exists) {
            false
        } else {
            users.add(Pair(email, password))
            true
        }
    }

    fun login(email: String, password: String): Boolean {

        return users.any {
            it.first == email && it.second == password
        }
    }
}