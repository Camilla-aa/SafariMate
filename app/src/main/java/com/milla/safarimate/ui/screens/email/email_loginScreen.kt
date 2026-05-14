package com.milla.safarimate.ui.screens.email

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.platform.LocalContext
import com.milla.safarimate.data.AuthViewModel
import androidx.compose.ui.platform.LocalInspectionMode

@Composable
fun Email_loginScreen(navController: NavController){

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current

    val isPreview = LocalInspectionMode.current

    val authViewModel =
        if (!isPreview) {
            AuthViewModel(navController, context)
        } else {
            null
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F3))
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        Text(
            text = "Create an Account",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 👤 Username Field
        TextField(
            value = username,
            onValueChange = { username = it },
            placeholder = { Text("Enter username") },

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp)),

            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 📧 Email Field
        TextField(
            value = email,
            onValueChange = { email = it },
            placeholder = { Text("Enter your email") },

            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Email,
                    contentDescription = "Email"
                )
            },

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp)),

            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔒 Password Field
        TextField(
            value = password,
            onValueChange = { password = it },
            placeholder = { Text("Enter password") },

            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Password")
            },

            trailingIcon = {
                IconButton(onClick = {
                    passwordVisible = !passwordVisible
                }) {
                    Icon(
                        imageVector =
                            if (passwordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,

                        contentDescription = "Toggle Password"
                    )
                }
            },

            visualTransformation =
                if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp)),

            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 🔒 Confirm Password Field
        TextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            placeholder = { Text("Confirm password") },

            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = "Confirm Password")
            },

            trailingIcon = {
                IconButton(onClick = {
                    confirmPasswordVisible = !confirmPasswordVisible
                }) {
                    Icon(
                        imageVector =
                            if (confirmPasswordVisible)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,

                        contentDescription = "Toggle Confirm Password"
                    )
                }
            },

            visualTransformation =
                if (confirmPasswordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),

            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp)),

            singleLine = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🔘 Continue Button
        Button(
            onClick = {

                authViewModel?.signup(
                    username,
                    email,
                    password,
                    confirmPassword
                )
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFD4A373)
            ),

            modifier = Modifier.fillMaxWidth()

        ) {
            Text(
                text = "Continue",
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Email_loginScreenPreview(){

    Email_loginScreen(
        rememberNavController()
    )
}