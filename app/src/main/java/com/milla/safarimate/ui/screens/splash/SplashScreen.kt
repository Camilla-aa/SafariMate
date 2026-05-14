package com.milla.safarimate.ui.screens.splash

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.R
import com.milla.safarimate.navigation.ROUT_ONBOARDING
import com.milla.safarimate.ui.theme.Frozen
import com.milla.safarimate.ui.theme.brown1
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun SplashScreen(navController: NavController) {
    //NAVIGATION
val coroutine = rememberCoroutineScope()
    coroutine.launch {
        delay(2000)
        navController.navigate(ROUT_ONBOARDING)
    }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }
    AnimatedVisibility(visible = visible) {
        // Column content
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1B1B1B)) // 🎨 dark background
    ) {



            Column(
                modifier = Modifier
                    .align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🖼 LOGO
                Image(
                    painter = painterResource(id = R.drawable.safari),
                    contentDescription = "SafariMate Logo",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(200.dp)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // 🧭 APP NAME
                Text(
                    text = "SafariMate",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontFamily = FontFamily.Serif
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ✨ TAGLINE
                Text(
                    text = "Explore Kenya with ease",
                    fontSize = 20.sp,
                    color = Color.LightGray,
                    fontFamily = FontFamily.Serif
                )
            }
        }
    }


    }

@Preview(showBackground = true)
@Composable
fun SplashScreen() {
    SplashScreen(rememberNavController())
    }
