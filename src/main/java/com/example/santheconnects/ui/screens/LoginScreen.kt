package com.example.santheconnects.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.santheconnects.ui.theme.MainPurple

@Composable
fun LoginScreen(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel()
) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var isCreateAccount by remember {
        mutableStateOf(false)
    }

    var message by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MainPurple.copy(alpha = 0.12f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .padding(24.dp),

        contentAlignment = Alignment.Center
    ) {

        Card(
            shape = RoundedCornerShape(32.dp),

            elevation =
                CardDefaults.cardElevation(8.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(28.dp),

                horizontalAlignment =
                    Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Santhe Connects",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = MainPurple
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Discover Bangalore Markets",
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(30.dp))

                OutlinedTextField(
                    value = email,

                    onValueChange = {
                        email = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Email")
                    },

                    singleLine = true,

                    shape = RoundedCornerShape(20.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = password,

                    onValueChange = {
                        password = it
                    },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Password")
                    },

                    visualTransformation =
                        PasswordVisualTransformation(),

                    singleLine = true,

                    shape = RoundedCornerShape(20.dp)
                )

                Spacer(modifier = Modifier.height(28.dp))

                Button(
                    onClick = {

                        val validDomains = listOf(

                            "@gmail.com",
                            "@yahoo.com",
                            "@outlook.com",
                            "@hotmail.com"
                        )

                        if (
                            email.isBlank() ||
                            validDomains.none {
                                email.endsWith(it)
                            }
                        ) {

                            message = "Enter valid email"

                            return@Button
                        }

                        if (password.length < 6) {

                            message =
                                "Password must be at least 6 characters"

                            return@Button
                        }

                        if (isCreateAccount) {

                            val success =
                                authViewModel.register(
                                    email,
                                    password
                                )

                            message =
                                if (success)
                                    "Account Created Successfully"
                                else
                                    "User Already Exists"

                        } else {

                            val success =
                                authViewModel.login(
                                    email,
                                    password
                                )

                            if (success) {

                                UserSession.userEmail = email

                                navController.navigate("home")

                            } else {

                                message =
                                    "Invalid Credentials"
                            }
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    shape = RoundedCornerShape(20.dp)
                ) {

                    Text(
                        text =
                            if (isCreateAccount)
                                "Create Account"
                            else
                                "Login",

                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(
                    onClick = {

                        isCreateAccount =
                            !isCreateAccount

                        message = ""
                    }
                ) {

                    Text(
                        if (isCreateAccount)
                            "Already have an account? Login"
                        else
                            "Create Account"
                    )
                }

                if (message.isNotEmpty()) {

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    Text(
                        text = message,
                        color =
                            MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}