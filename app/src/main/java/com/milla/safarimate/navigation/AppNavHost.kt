package com.milla.safarimate.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.ui.screens.destination.DestinationDetailsScreen
import com.milla.safarimate.ui.screens.details.ItineraryDetailsScreen
import com.milla.safarimate.ui.screens.email.Email_loginScreen
import com.milla.safarimate.ui.screens.explore.ExploreScreen
import com.milla.safarimate.ui.screens.home.HomeScreen
import com.milla.safarimate.ui.screens.itineraries.ItinerariesScreen
import com.milla.safarimate.ui.screens.login.LoginScreen
import com.milla.safarimate.ui.screens.onboarding.OnBoardingScreen
import com.milla.safarimate.ui.screens.onboarding.OnBoardingScreen2
import com.milla.safarimate.ui.screens.onboarding.OnBoardingScreen3
import com.milla.safarimate.ui.screens.profile.ProfileScreen
import com.milla.safarimate.ui.screens.saved.SavedScreen
import com.milla.safarimate.ui.screens.splash.SplashScreen
import com.milla.safarimate.viewmodel.SavedViewModel


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    savedViewModel: SavedViewModel,
    startDestination: String = ROUT_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUT_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUT_ONBOARDING) {
            OnBoardingScreen(navController)
        }
        composable(ROUT_ONBOARDING2) {
            OnBoardingScreen2(navController)
        }
        composable(ROUT_ONBOARDING3) {
            OnBoardingScreen3(navController)
        }
        composable(ROUT_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUT_EMAIL) {
            Email_loginScreen(navController)
        }
        composable(ROUT_HOME) {
            HomeScreen(navController)
        }
        composable(ROUT_EXPLORE) {
            ExploreScreen(navController)
        }
        composable(ROUT_DESTINATION) { backStackEntry ->

            val name = backStackEntry.arguments?.getString("name") ?: ""

            DestinationDetailsScreen(
                name = name,
                navController = navController
            )
        }
        composable("itineraries/{name}") { backStackEntry ->

            val name = backStackEntry.arguments?.getString("name") ?: ""

            ItinerariesScreen(
                name = name,
                navController = navController
            )
        }
        composable("itinerary_details/{title}/{destination}") { backStackEntry ->

            val title = backStackEntry.arguments?.getString("title") ?: ""
            val destination = backStackEntry.arguments?.getString("destination") ?: ""

            ItineraryDetailsScreen(
                title = title.replace("_", " "),
                destination = destination,
                navController = navController,
                savedViewModel = savedViewModel   // ✅ ADD THIS
            )
        }

        composable("saved") {
            SavedScreen(
                navController = navController,
                savedViewModel = savedViewModel
            )
        }
        composable(ROUT_PROFILE) {
            ProfileScreen(
                navController = navController,
                savedViewModel = savedViewModel,
                userName = "Camilla Aletia" // 🔹 replace later with real user
            )
        }
    }
}