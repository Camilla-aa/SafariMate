package com.milla.safarimate.ui.screens.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.milla.safarimate.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun OnBoardingScreen3(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F6F3))
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,

    )
    {
        Text(
            text = "Skip",
            modifier = Modifier
                .align(Alignment.End)
                .clickable { navController.navigate("login") }
        )

        Image(
            painter = painterResource(R.drawable.onboarding3),
            contentDescription = null,
            modifier = Modifier.size(500.dp)
        )

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = "Travel Smart",
            fontSize = 24.sp,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F1F1F)
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Get tips, budgets and guidance for a smooth journey.",
            fontSize = 20.sp,
            color = Color.Gray,
            fontFamily = FontFamily.Serif,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { navController.navigate("login") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4A373)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get Started", color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnBoardingScreen3Preview(){
    OnBoardingScreen3(rememberNavController())
}