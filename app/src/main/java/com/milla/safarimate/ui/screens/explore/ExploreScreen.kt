package com.milla.safarimate.ui.screens.explore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.milla.safarimate.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.ui.theme.Frozen

@Composable
fun ExploreScreen(navController: NavController){
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }
    var selectedTab by remember { mutableStateOf(1) } // Explore = 1

    val destinations = listOf(
        Triple("Diani Beach", "Beaches", R.drawable.diani),
        Triple("Maasai Mara", "Safaris", R.drawable.mara),
        Triple("Nairobi National Park", "Cities", R.drawable.nairobi),
        Triple("Mount Kenya", "Hiking", R.drawable.mountkenya)
    )

    Scaffold(

        // 🔻 BOTTOM NAV BAR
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

        // 🔥 YOUR ORIGINAL CONTENT (UNCHANGED)
        Column(
            modifier = Modifier
                .padding(padding) // VERY IMPORTANT
                .fillMaxSize()
                .background(Color(0xFFF8F6F3))
                .padding(16.dp)
        ) {

            // 🔍 Search Bar
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Search destinations, safaris, trips...") },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp)),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            val categories = listOf(
                "All", "Beaches", "Safaris", "Cities", "Hiking"
            )

            // 🧭 Categories
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->

                    AssistChip(
                        onClick = { selectedCategory = category },
                        label = { Text(category) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor =
                                if (selectedCategory == category)
                                    Color(0xFFD4A373)
                                else Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 🔍 Filtering
            val filteredList = destinations.filter {

                val matchesSearch =
                    it.first.contains(searchQuery, ignoreCase = true) ||
                            it.second.contains(searchQuery, ignoreCase = true)

                val matchesCategory =
                    selectedCategory == "All" || it.second == selectedCategory

                matchesSearch && matchesCategory
            }

            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No destinations found 😢")
                }
            } else {

                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    items(filteredList) { destination ->

                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("details/${destination.first}")
                                }
                        ) {

                            Column {

                                Image(
                                    painter = painterResource(destination.third),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.height(120.dp)
                                )

                                Text(
                                    text = destination.first,
                                    modifier = Modifier.padding(8.dp)
                                )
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
fun ExploreScreenPreview(){
    ExploreScreen(rememberNavController())
}


