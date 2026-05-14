package com.milla.safarimate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.milla.safarimate.navigation.AppNavHost
import androidx.lifecycle.viewmodel.compose.viewModel
import com.milla.safarimate.viewmodel.SavedViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val savedViewModel: SavedViewModel = viewModel()

            AppNavHost(savedViewModel = savedViewModel)

        }
    }
}

