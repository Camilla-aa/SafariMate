package com.milla.safarimate.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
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
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType.Companion.Text
import com.milla.safarimate.R
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.milla.safarimate.ui.theme.Frozen

@Composable
fun HomeScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar (containerColor = Frozen) {

                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = {
                        selectedTab = 0
                        navController.navigate("home") {
                            popUpTo("home")
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = {
                        selectedTab = 1
                        navController.navigate("explore")
                    },
                    icon = { Icon(Icons.Default.Explore, contentDescription = null) },
                    label = { Text("Explore") }
                )


                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = {
                        selectedTab = 2
                        navController.navigate("saved")
                    },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    label = { Text("Saved") }
                )

                NavigationBarItem(
                    selected = selectedTab == 3,
                    onClick = {
                        selectedTab = 3
                        navController.navigate("profile")
                    },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Profile") }
                )
            }
        }
    ) { padding ->

        if (selectedTab == 0) {

            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .background(Color(0xFFF8F6F3))
                    .padding(16.dp)
            ) {

                // 🔍 Search Bar
                item {
                    TextField(
                        value = "",
                        onValueChange = {},
                        placeholder = { Text("Search destinations...") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp)),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color.LightGray,
                            focusedContainerColor = Color.White
                        ),
                        singleLine = true)


                    Spacer(modifier = Modifier.height(20.dp))
                }

                // 🌍 Featured
                item {
                    Text(
                        text = "Featured Destinations",
                        fontSize = 18.sp,
                        color = Frozen,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {

                        // Card 1
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.width(160.dp)
                        ) {
                            Column {
                                Image(
                                    painter = painterResource(R.drawable.diani),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.height(120.dp)
                                )
                                Text(
                                    "Diani Beach",
                                    modifier = Modifier.padding(8.dp),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        // Card 2
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.width(160.dp)
                        ) {
                            Column {
                                Image(
                                    painter = painterResource(R.drawable.mara),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.height(120.dp)
                                )
                                Text(
                                    "Maasai Mara",
                                    modifier = Modifier.padding(8.dp),
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }

                // 🧳 Itineraries
                item {
                    Text(
                        text = "Popular Itineraries",
                        fontSize = 18.sp,
                        color = Frozen,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                items(2) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                "3-Day Maasai Mara Safari",
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Wildlife, game drives, and nature",
                                fontSize = 12.sp,
                                color = Color.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }

                // 💡 Travel Tips
                item {
                    Text(
                        text = "Travel Tips",
                        fontSize = 18.sp,
                        color = Frozen,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                items(1) {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Carry sunscreen and light clothing for coastal trips.",
                            modifier = Modifier.padding(12.dp)
                        )
                        Text(
                            "Use Kenyan Shillings.Credit cards are accepted in major cities.",
                            modifier = Modifier.padding(12.dp)
                        )
                        Text(
                            "Always ask permission before photographing people. Bring extra batteries.",
                            modifier = Modifier.padding(12.dp)
                        )
                        Text(
                            "Stay with your guide in wildlife areas. Keep valuables secure.",
                            modifier = Modifier.padding(12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Coming Soon")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview(){
    HomeScreen(rememberNavController())
}