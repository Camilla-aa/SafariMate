package com.milla.safarimate.ui.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import com.milla.safarimate.R
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.ui.theme.Frozen
import com.milla.safarimate.viewmodel.SavedViewModel

@Composable
fun ProfileScreen(
    navController: NavController,
    savedViewModel: SavedViewModel,
    userName: String
) {

    val savedTrips = savedViewModel.saved
    var selectedTab by remember { mutableStateOf(3) } // Profile = 3

    Scaffold(

        // 🔻 Bottom Navigation
        bottomBar = {
            NavigationBar (containerColor = Frozen) {

                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        navController.navigate("home")
                    },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate("explore")
                    },
                    icon = { Icon(Icons.Default.Explore, null) },
                    label = { Text("Explore") }
                )

                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate("saved")
                    },
                    icon = { Icon(Icons.Default.Favorite, null) },
                    label = { Text("Saved") }
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = {
                        selectedTab = 3
                        navController.navigate("profile")
                    },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Profile") }
                )
            }
        }

    ) { padding ->

        // 🔥 YOUR ORIGINAL UI (UNCHANGED, just padded)
        Column(
            modifier = Modifier
                .padding(padding) // 🔥 IMPORTANT
                .fillMaxSize()
                .background(Color(0xFFF8F6F3))
                .padding(16.dp)
        ) {

            // 🔝 TITLE
            Text(
                text = "Profile",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 👤 PROFILE SECTION
            Row(verticalAlignment = Alignment.CenterVertically) {

                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .clip(CircleShape)
                        .background(Frozen),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = userName.ifEmpty { "Guest User" },
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text("Traveler", color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 🧭 MY TRIPS
            Text(
                text = "My Trips",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (savedTrips.isEmpty()) {
                Text("No saved trips yet 😢", color = Color.Gray)
            } else {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.height(200.dp)
                ) {

                    items(savedTrips) { trip ->

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(140.dp)
                                .clickable {
                                    navController.navigate(
                                        "itinerary_details/${
                                            trip.first.replace(
                                                " ",
                                                "_"
                                            )
                                        }/${trip.second}"
                                    )
                                }
                        ) {

                            val imageRes = when (trip.second) {
                                "Diani Beach" -> R.drawable.diani
                                "Maasai Mara" -> R.drawable.mara
                                "Mount Kenya" -> R.drawable.mountkenya
                                else -> R.drawable.nairobi
                            }

                            Box {

                                Image(
                                    painter = painterResource(imageRes),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )

                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(
                                            brush = Brush.verticalGradient(
                                                colors = listOf(
                                                    Color.Transparent,
                                                    Color.Black.copy(alpha = 0.7f)
                                                )
                                            )
                                        )
                                )

                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(12.dp)
                                ) {

                                    Text(
                                        text = trip.first,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Text(
                                        text = trip.second,
                                        color = Color.LightGray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ⚙ SETTINGS
            ProfileItem("Settings", Icons.Default.Settings) {
                // TODO
            }

            // 🚪 LOGOUT
            ProfileItem("Logout", Icons.Default.ExitToApp) {
                navController.navigate("login") {
                    popUpTo("home") { inclusive = true }
                }
            }
        }
    }




    }


@Composable
fun ProfileItem(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        Text(title)
    }
}


@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview(){

    val navController = rememberNavController()
    val savedViewModel: SavedViewModel = viewModel() // ✅ FIX

    // optional: add preview data
    LaunchedEffect(Unit) {
        savedViewModel.save("Safari Adventure", "Maasai Mara")
        savedViewModel.save("Beach Getaway", "Diani Beach")
    }

    ProfileScreen(
        navController = navController,
        savedViewModel = savedViewModel,
        userName = "Camilla Aletia"
    )
}