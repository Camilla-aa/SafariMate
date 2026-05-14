package com.milla.safarimate.data

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.milla.safarimate.models.User

class AuthViewModel(
    var navController: NavController,
    var context: Context
) {

    private val mAuth: FirebaseAuth = FirebaseAuth.getInstance()

    fun signup(
        username: String,
        email: String,
        password: String,
        confirmPassword: String
    ) {

        // ✅ Validation
        if (
            username.isBlank() ||
            email.isBlank() ||
            password.isBlank() ||
            confirmPassword.isBlank()
        ) {

            Toast.makeText(
                context,
                "Please fill all fields",
                Toast.LENGTH_LONG
            ).show()

        }

        else if (password != confirmPassword) {

            Toast.makeText(
                context,
                "Passwords do not match",
                Toast.LENGTH_LONG
            ).show()

        }

        else {

            // 🔥 Firebase Authentication
            mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener {

                    if (it.isSuccessful) {

                        val uid = mAuth.currentUser!!.uid

                        val userData = User(
                            username = username,
                            email = email,
                            password = password,
                            uid = uid
                        )

                        // 🔥 Save to Realtime Database
                        val regRef = FirebaseDatabase
                            .getInstance()
                            .getReference("Users/$uid")

                        regRef.setValue(userData)
                            .addOnCompleteListener { result ->

                                if (result.isSuccessful) {

                                    Toast.makeText(
                                        context,
                                        "Registered Successfully",
                                        Toast.LENGTH_LONG
                                    ).show()

                                    navController.navigate("home")

                                } else {

                                    Toast.makeText(
                                        context,
                                        result.exception!!.message,
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            }

                    } else {

                        Toast.makeText(
                            context,
                            it.exception!!.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
        }
    }
}