package com.milla.safarimate.ui.screens.saved

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.milla.safarimate.R
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.ui.theme.Frozen
import com.milla.safarimate.viewmodel.SavedViewModel

@Composable
fun SavedScreen(
    navController: NavController,
    savedViewModel: SavedViewModel   // ✅ ADD THIS
) { val savedList = savedViewModel.saved
    var selectedTab by remember { mutableStateOf(2) } // Saved = 2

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

        // 🔥 YOUR ORIGINAL UI (UNCHANGED, just added padding)
        Column(
            modifier = Modifier
                .padding(padding) // 🔥 IMPORTANT
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Text(
                text = "Saved Itineraries",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (savedList.isEmpty()) {
                Text("No saved items yet 😢")
            } else {

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(savedList) { item ->

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clickable {
                                    navController.navigate(
                                        "itinerary_details/${
                                            item.first.replace(" ", "_")
                                        }/${item.second}"
                                    )
                                }
                        ) {

                            val imageRes = when (item.second) {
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
                                        text = item.first,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(4.dp))

                                    Text(
                                        text = item.second,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    Box(
                                        modifier = Modifier
                                            .background(
                                                Color.Red.copy(alpha = 0.8f),
                                                RoundedCornerShape(8.dp)
                                            )
                                            .clickable {
                                                savedViewModel.remove(item)
                                            }
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "Remove",
                                            color = Color.White,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun SavedScreenPreview(){

    val navController = rememberNavController()
    val savedViewModel: SavedViewModel = viewModel() // ✅ FIX

    SavedScreen(
        navController = navController,
        savedViewModel = savedViewModel
    )
}